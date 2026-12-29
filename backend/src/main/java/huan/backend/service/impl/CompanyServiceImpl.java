package huan.backend.service.impl;

import huan.backend.dto.request.CompanyRequest;
import huan.backend.dto.response.CompanyResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Company;
import huan.backend.entity.User;
import huan.backend.enums.ErrorCode;
import huan.backend.enums.Role;
import huan.backend.exception.AppException;
import huan.backend.mapper.CompanyMapper;
import huan.backend.repository.CompanyRepository;
import huan.backend.repository.UserRepository;
import huan.backend.service.CompanyService;
import huan.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final CompanyMapper companyMapper;

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CompanyResponse> getCompanies(String keyword, Pageable pageable) {
        Page<Company> page = StringUtils.hasText(keyword)
                ? companyRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable)
                : companyRepository.findAll(pageable);

        List<CompanyResponse> content = page.getContent().stream()
                .map(companyMapper::toResponse)
                .toList();
        return PageResponse.<CompanyResponse>builder()
                .data(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(Long id) {
        return companyMapper.toResponse(findCompanyOrThrow(id));
    }

    @Override
    @Transactional
    public CompanyResponse createCompany(CompanyRequest request) {
        User currentUser = userService.getCurrentUser();
        if (currentUser.getRole() == Role.EMPLOYER && currentUser.getCompany() != null) {
            throw new AppException(ErrorCode.USER_ALREADY_HAS_COMPANY);
        }

        if (StringUtils.hasText(request.getTaxCode()) && companyRepository.existsByTaxCode(request.getTaxCode())) {
            throw new AppException(ErrorCode.COMPANY_TAX_CODE_EXISTED);
        }

        Company company = companyRepository.save(companyMapper.toEntity(request));
        if (currentUser.getRole() == Role.EMPLOYER) {
            currentUser.setCompany(company);
            userRepository.save(currentUser);
        }
        return companyMapper.toResponse(company);
    }

    @Override
    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyRequest request) {
        Company company = findCompanyOrThrow(id);
        verifyCompanyOwnership(company);

        if (StringUtils.hasText(request.getTaxCode())
                && companyRepository.existsByTaxCodeAndIdNot(request.getTaxCode(), id)) {
            throw new AppException(ErrorCode.COMPANY_TAX_CODE_EXISTED);
        }

        companyMapper.updateEntity(company, request);
        return companyMapper.toResponse(companyRepository.save(company));
    }

    @Override
    @Transactional
    public void deleteCompany(Long id) {
        Company company = findCompanyOrThrow(id);
        companyRepository.delete(company);
    }

    @Override
    public Company findCompanyOrThrow(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.COMPANY_NOT_FOUND));
    }

    @Override
    public void verifyCompanyOwnership(Company company) {
        User currentUser = userService.getCurrentUser();
        if (currentUser.getRole() == Role.ADMIN) {
            return;
        }
        if (currentUser.getCompany() == null || !currentUser.getCompany().getId().equals(company.getId())) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }
    }
}