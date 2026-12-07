package huan.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
public class CompanyRequest {

    @NotBlank(message = "NOT_NULL")
    @Size(min = 2, max = 255, message = "INVALID_SIZE")
    private String name;

    @Size(max = 50, message = "INVALID_SIZE")
    private String taxCode;

    @Size(max = 255, message = "INVALID_SIZE")
    private String website;

    @Size(max = 500, message = "INVALID_SIZE")
    private String logoUrl;

    @Min(value = 1, message = "INVALID_MIN")
    private Integer companySize;

    @Size(max = 255, message = "INVALID_SIZE")
    private String description;

    @Size(max = 100, message = "INVALID_SIZE")
    private String address;
}
