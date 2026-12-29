package huan.backend.service;

import huan.backend.dto.request.ApplicationRequest;
import huan.backend.dto.request.UpdateApplicationStatusRequest;
import huan.backend.dto.response.ApplicationResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.enums.Status;
import org.springframework.data.domain.Pageable;

public interface ApplicationService {

    ApplicationResponse apply(ApplicationRequest request);

    PageResponse<ApplicationResponse> getMyApplications(Pageable pageable);

    PageResponse<ApplicationResponse> getApplicationsByJob(Long jobId, Status status, Pageable pageable);

    ApplicationResponse getApplicationById(Long id);

    ApplicationResponse updateStatus(Long id, UpdateApplicationStatusRequest request);

    void withdrawApplication(Long id);
}