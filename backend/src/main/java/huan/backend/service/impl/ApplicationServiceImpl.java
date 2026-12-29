package huan.backend.service.impl;

import huan.backend.dto.request.ApplicationRequest;
import huan.backend.dto.request.UpdateApplicationStatusRequest;
import huan.backend.dto.response.ApplicationResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Application;
import huan.backend.entity.Job;
import huan.backend.entity.User;
import huan.backend.enums.ErrorCode;
import huan.backend.enums.Role;
import huan.backend.enums.Status;
import huan.backend.exception.AppException;
import huan.backend.mapper.ApplicationMapper;
import huan.backend.repository.ApplicationRepository;
import huan.backend.service.ApplicationService;
import huan.backend.service.CompanyService;
import huan.backend.service.JobService;
import huan.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobService jobService;
    private final CompanyService companyService;
    private final UserService userService;
    private final ApplicationMapper applicationMapper;

    @Override
    @Transactional
    public ApplicationResponse apply(ApplicationRequest request) {
        User currentUser = userService.getCurrentUser();
        Job job = jobService.findJobOrThrow(request.getJobId());

        if (applicationRepository.existsByUserIdAndJobId(currentUser.getId(), job.getId())) {
            throw new AppException(ErrorCode.ALREADY_APPLIED);
        }

        Application application = Application.builder()
                .cvUrl(request.getCvUrl())
                .status(Status.PENDING)
                .createdDate(LocalDate.now())
                .user(currentUser)
                .job(job)
                .build();

        return applicationMapper.toResponse(applicationRepository.save(application));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ApplicationResponse> getMyApplications(Pageable pageable) {
        User currentUser = userService.getCurrentUser();
        Page<Application> page = applicationRepository.findByUserId(currentUser.getId(), pageable);
        return toPageResponse(page);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ApplicationResponse> getApplicationsByJob(Long jobId, Status status, Pageable pageable) {
        Job job = jobService.findJobOrThrow(jobId);
        companyService.verifyCompanyOwnership(job.getCompany());

        Page<Application> page = status == null
                ? applicationRepository.findByJobId(jobId, pageable)
                : applicationRepository.findByJobIdAndStatus(jobId, status, pageable);

        return toPageResponse(page);
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(Long id) {
        Application application = findApplicationOrThrow(id);
        User currentUser = userService.getCurrentUser();

        boolean isCandidateOwner = application.getUser().getId().equals(currentUser.getId());
        boolean isEmployerOwner = currentUser.getCompany() != null
                && currentUser.getCompany().getId().equals(application.getJob().getCompany().getId());

        if (currentUser.getRole() != Role.ADMIN && !isCandidateOwner && !isEmployerOwner) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }

        return applicationMapper.toResponse(application);
    }

    @Override
    @Transactional
    public ApplicationResponse updateStatus(Long id, UpdateApplicationStatusRequest request) {
        Application application = findApplicationOrThrow(id);
        companyService.verifyCompanyOwnership(application.getJob().getCompany());

        application.setStatus(request.getStatus());
        return applicationMapper.toResponse(applicationRepository.save(application));
    }

    @Override
    @Transactional
    public void withdrawApplication(Long id) {
        Application application = findApplicationOrThrow(id);
        User currentUser = userService.getCurrentUser();

        if (currentUser.getRole() != Role.ADMIN) {
            if (!application.getUser().getId().equals(currentUser.getId())) {
                throw new AppException(ErrorCode.UNAUTHORIZED);
            }
            if (application.getStatus() != Status.PENDING) {
                throw new AppException(ErrorCode.CANNOT_WITHDRAW_APPLICATION);
            }
        }

        applicationRepository.delete(application);
    }

    private Application findApplicationOrThrow(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.APPLICATION_NOT_FOUND));
    }

    private PageResponse<ApplicationResponse> toPageResponse(Page<Application> page) {
        List<ApplicationResponse> content = page.getContent().stream()
                .map(applicationMapper::toResponse)
                .toList();
        return PageResponse.<ApplicationResponse>builder()
                .data(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }
}