package com.daniel.ecommerceapi.controller;

import com.daniel.ecommerceapi.dto.request.CategoryRequest;
import com.daniel.ecommerceapi.dto.response.ApiResponse;
import com.daniel.ecommerceapi.dto.response.CategoryResponse;
import com.daniel.ecommerceapi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(@RequestBody @Valid CategoryRequest request) {
        CategoryResponse response = categoryService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<CategoryResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CategoryResponse>>> findAll(Pageable pageable) {
        Page<CategoryResponse> response = categoryService.findAll(pageable);

        return ResponseEntity.ok(
                ApiResponse.<Page<CategoryResponse>>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> findById(@PathVariable Long id) {
        CategoryResponse response = categoryService.findById(id);

        return ResponseEntity.ok(
                ApiResponse.<CategoryResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> update(@PathVariable Long id,
                                                                @RequestBody @Valid CategoryRequest request) {
        CategoryResponse response = categoryService.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.<CategoryResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        categoryService.delete(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .data(null)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }
}
