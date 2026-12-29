package huan.backend.service;

import huan.backend.dto.request.ChangePasswordRequest;
import huan.backend.dto.request.UpdateUserRequest;
import huan.backend.dto.response.PageResponse;
import huan.backend.dto.response.UserResponse;
import huan.backend.entity.User;
import org.springframework.data.domain.Pageable;

public interface UserService {

    User getCurrentUser();

    UserResponse getMyProfile();

    UserResponse updateMyProfile(UpdateUserRequest request);

    void changePassword(ChangePasswordRequest request);

    PageResponse<UserResponse> getAllUsers(Pageable pageable);

    UserResponse getUserById(Long id);

    void deleteUser(Long id);
}