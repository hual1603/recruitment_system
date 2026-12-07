package huan.backend.mapper;

import huan.backend.dto.request.JobRequest;
import huan.backend.dto.response.JobResponse;
import huan.backend.entity.Job;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        uses = {CategoryMapper.class, CompanyMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface JobMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    Job toEntity(JobRequest request);

    JobResponse toResponse(Job job);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    void updateEntity(@MappingTarget Job job, JobRequest request);
}
