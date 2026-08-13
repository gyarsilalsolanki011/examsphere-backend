package com.eleven_dev_cafe.examsphere.controller.adminControllers;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.CategoryDTO;
import com.eleven_dev_cafe.examsphere.model.entity.Category;
import com.eleven_dev_cafe.examsphere.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN').or hasRole('SUPER_ADMIN')")
public class CategoryController {

    private final CategoryService categoryService;

    // Create Category
    @PostMapping("/create")
    public ResponseEntity<ApiResponseDTO<Category>>createCategory(
            @RequestBody CategoryDTO category){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoryService.createCategory(category));
    }

    // Update Category
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Category>> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryDTO category){

        return ResponseEntity.ok(
                categoryService.updateCategory(id, category)
        );
    }

    // Delete Category
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<String>> deleteCategory(
            @PathVariable Long id){

        categoryService.deleteCategory(id);
        return ResponseEntity.ok(new ApiResponseDTO<>(true, "Category deleted successfully", "With id: "+id.toString()));
    }

    // Get All Categories
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<Category>>> getAllCategories(){

        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    // Get Category By id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Category>> getCategoryById(
            @PathVariable Long id){

        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }
}
