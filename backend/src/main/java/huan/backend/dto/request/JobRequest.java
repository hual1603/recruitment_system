package huan.backend.dto.request;

import huan.backend.enums.City;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class JobRequest {

    @NotBlank(message = "NOT_NULL")
    @Size(min = 2, max = 255, message = "INVALID_SIZE")
    private String name;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String description;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String requirements;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String benefits;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String salary;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String location;

    @NotNull(message = "NOT_NULL")
    private City city;

    @NotBlank(message = "NOT_NULL")
    @Size(max = 255, message = "INVALID_SIZE")
    private String type;

    @Min(value = 0, message = "INVALID_MIN")
    private Double experience;

    @NotNull(message = "NOT_NULL")
    private Long categoryId;

    private Long companyId;
}
