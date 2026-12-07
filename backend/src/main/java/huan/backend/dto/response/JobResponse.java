package huan.backend.dto.response;

import huan.backend.enums.City;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobResponse {
    private Long id;
    private String name;
    private String description;
    private String requirements;
    private String benefits;
    private String salary;
    private String location;
    private City city;
    private String type;
    private Double experience;
    private LocalDate createdDate;
    private CategoryResponse category;
    private CompanyResponse company;
}
