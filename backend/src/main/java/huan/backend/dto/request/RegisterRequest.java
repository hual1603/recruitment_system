package huan.backend.dto.request;

import huan.backend.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "NOT_NULL")
    @Email(message = "INVALID_EMAIL")
    private String email;

    @NotBlank(message = "NOT_NULL")
    @Size(min = 6, max = 100, message = "INVALID_SIZE")
    private String password;

    @NotBlank(message = "NOT_NULL")
    @Size(min = 2, max = 50, message = "INVALID_SIZE")
    private String fullName;

    @Pattern(regexp = "^(\\+84|0)[0-9]{9,10}$", message = "INVALID_PHONE")
    private String phone;

    private Role role;
}
