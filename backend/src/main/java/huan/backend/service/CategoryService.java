package huan.backend.service;

import huan.backend.dto.request.CategoryRequest;
import huan.backend.dto.response.CategoryResponse;
import huan.backend.dto.response.JobResponse;
import huan.backend.dto.response.PageResponse;
import huan.backend.entity.Category;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAllCategories();

    PageResponse<JobResponse> getCategoryById(Long id, Pageable pageable);

    CategoryResponse createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);

    Category findCategory(Long id);
}