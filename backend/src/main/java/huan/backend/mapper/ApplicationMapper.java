package huan.backend.mapper;

import huan.backend.dto.response.ApplicationResponse;
import huan.backend.entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ApplicationMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.fullName", target = "candidateName")
    @Mapping(source = "user.email", target = "candidateEmail")
    @Mapping(source = "user.phone", target = "candidatePhone")
    @Mapping(source = "job.id", target = "jobId")
    @Mapping(source = "job.name", target = "jobName")
    @Mapping(source = "job.company.name", target = "companyName")
    ApplicationResponse toResponse(Application application);
}
