package huan.backend.service.impl;

import huan.backend.dto.request.JobRequest;
import huan.backend.dto.response.JobResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Category;
import huan.backend.entity.Company;
import huan.backend.entity.Job;
import huan.backend.entity.User;
import huan.backend.enums.City;
import huan.backend.enums.ErrorCode;
import huan.backend.enums.Role;
import huan.backend.exception.AppException;
import huan.backend.mapper.JobMapper;
import huan.backend.repository.JobRepository;
import huan.backend.service.CategoryService;
import huan.backend.service.CompanyService;
import huan.backend.service.JobService;
import huan.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CategoryService categoryService;
    private final CompanyService companyService;
    private final UserService userService;
    private final JobMapper jobMapper;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<JobResponse> searchJobs(
            String keyword,
            City city,
            Long categoryId,
            Long companyId,
            String type,
            Double maxExperience,
            Pageable pageable) {
        String normalizedKeyword = StringUtils.hasText(keyword) ? keyword.trim() : null;
        String normalizedType = StringUtils.hasText(type) ? type.trim() : null;

        Page<Job> page = jobRepository.searchJobs(
                normalizedKeyword, city, categoryId, companyId, normalizedType, maxExperience, pageable);

        return toPageResponse(page);
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {
        return jobMapper.toResponse(findJobOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<JobResponse> getMyCompanyJobs(Pageable pageable) {
        User currentUser = userService.getCurrentUser();
        if (currentUser.getCompany() == null) {
            throw new AppException(ErrorCode.EMPLOYER_NO_COMPANY);
        }
        Page<Job> page = jobRepository.findByCompanyId(currentUser.getCompany().getId(), pageable);
        return toPageResponse(page);
    }

    @Override
    @Transactional
    public JobResponse createJob(JobRequest request) {
        User currentUser = userService.getCurrentUser();
        Company company = resolveCompanyForJobCreation(currentUser, request.getCompanyId());
        Category category = categoryService.findCategory(request.getCategoryId());

        Job job = jobMapper.toEntity(request);
        job.setCompany(company);
        job.setCategory(category);
        job.setCreatedDate(LocalDate.now());

        return jobMapper.toResponse(jobRepository.save(job));
    }

    @Override
    @Transactional
    public JobResponse updateJob(Long id, JobRequest request) {
        Job job = findJobOrThrow(id);
        companyService.verifyCompanyOwnership(job.getCompany());

        Category category = categoryService.findCategory(request.getCategoryId());
        jobMapper.updateEntity(job, request);
        job.setCategory(category);

        return jobMapper.toResponse(jobRepository.save(job));
    }

    @Override
    @Transactional
    public void deleteJob(Long id) {
        Job job = findJobOrThrow(id);
        companyService.verifyCompanyOwnership(job.getCompany());
        jobRepository.delete(job);
    }

    @Override
    public Job findJobOrThrow(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.JOB_NOT_FOUND));
    }

    private Company resolveCompanyForJobCreation(User currentUser, Long requestedCompanyId) {
        if (currentUser.getRole() == Role.ADMIN && requestedCompanyId != null) {
            return companyService.findCompanyOrThrow(requestedCompanyId);
        }
        if (currentUser.getCompany() == null) {
            throw new AppException(ErrorCode.EMPLOYER_NO_COMPANY);
        }
        return currentUser.getCompany();
    }

    private PageResponse<JobResponse> toPageResponse(Page<Job> page) {
        List<JobResponse> content = page.getContent().stream()
                .map(jobMapper::toResponse)
                .toList();
        return PageResponse.<JobResponse>builder()
                .data(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }
}