package huan.backend.mapper;

import huan.backend.dto.request.CategoryRequest;
import huan.backend.dto.response.CategoryResponse;
import huan.backend.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    Category toEntity(CategoryRequest request);

    CategoryResponse toResponse(Category category);

    void updateEntity(@MappingTarget Category category, CategoryRequest request);
}
