package com.daniel.ecommerceapi.controller;

import com.daniel.ecommerceapi.dto.request.CustomerRequest;
import com.daniel.ecommerceapi.dto.response.ApiResponse;
import com.daniel.ecommerceapi.dto.response.CustomerResponse;
import com.daniel.ecommerceapi.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> create(@RequestBody @Valid CustomerRequest request) {
        CustomerResponse response = customerService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<CustomerResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> findAll(Pageable pageable) {
        Page<CustomerResponse> response = customerService.findAll(pageable);

        return ResponseEntity.ok(
                ApiResponse.<Page<CustomerResponse>>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> findById(@PathVariable Long id) {
        CustomerResponse response = customerService.findById(id);

        return ResponseEntity.ok(
                ApiResponse.<CustomerResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> update(@PathVariable Long id,
                                                                @RequestBody @Valid CustomerRequest request) {
        CustomerResponse response = customerService.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.<CustomerResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        customerService.delete(id);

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
