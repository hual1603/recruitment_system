package huan.backend.service;

import huan.backend.dto.request.JobRequest;
import huan.backend.dto.response.JobResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Job;
import huan.backend.enums.City;
import org.springframework.data.domain.Pageable;

public interface JobService {

    PageResponse<JobResponse> searchJobs(
            String keyword,
            City city,
            Long categoryId,
            Long companyId,
            String type,
            Double maxExperience,
            Pageable pageable);

    JobResponse getJobById(Long id);

    PageResponse<JobResponse> getMyCompanyJobs(Pageable pageable);

    JobResponse createJob(JobRequest request);

    JobResponse updateJob(Long id, JobRequest request);

    void deleteJob(Long id);

    Job findJobOrThrow(Long id);
}