package huan.backend.service;

import huan.backend.dto.request.CompanyRequest;
import huan.backend.dto.response.CompanyResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Company;
import org.springframework.data.domain.Pageable;

public interface CompanyService {

    PageResponse<CompanyResponse> getCompanies(String keyword, Pageable pageable);

    CompanyResponse getCompanyById(Long id);

    CompanyResponse createCompany(CompanyRequest request);

    CompanyResponse updateCompany(Long id, CompanyRequest request);

    void deleteCompany(Long id);

    Company findCompanyOrThrow(Long id);

    void verifyCompanyOwnership(Company company);
}