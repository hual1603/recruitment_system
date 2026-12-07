package huan.backend.mapper;

import huan.backend.dto.request.CompanyRequest;
import huan.backend.dto.response.CompanyResponse;
import huan.backend.entity.Company;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CompanyMapper {

    Company toEntity(CompanyRequest request);

    CompanyResponse toResponse(Company company);

    void updateEntity(@MappingTarget Company company, CompanyRequest request);
}
