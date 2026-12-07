package huan.backend.mapper;

import huan.backend.dto.request.UpdateUserRequest;
import huan.backend.dto.response.UserResponse;
import huan.backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.name", target = "companyName")
    UserResponse toResponse(User user);

    void updateEntity(@MappingTarget User user, UpdateUserRequest request);
}
