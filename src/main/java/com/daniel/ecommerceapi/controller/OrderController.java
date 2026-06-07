package com.daniel.ecommerceapi.controller;

import com.daniel.ecommerceapi.dto.request.OrderRequest;
import com.daniel.ecommerceapi.dto.response.ApiResponse;
import com.daniel.ecommerceapi.dto.response.OrderResponse;
import com.daniel.ecommerceapi.enums.OrderStatus;
import com.daniel.ecommerceapi.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> create(@RequestBody @Valid OrderRequest request) {
        OrderResponse response = orderService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<OrderResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<OrderResponse>>> findAll(Pageable pageable) {
        Page<OrderResponse> response = orderService.findAll(pageable);

        return ResponseEntity.ok(
                ApiResponse.<Page<OrderResponse>>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> findById(@PathVariable Long id) {
        OrderResponse response = orderService.findById(id);

        return ResponseEntity.ok(
                ApiResponse.<OrderResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(@PathVariable Long id,
                                                                   @RequestParam OrderStatus status) {
        OrderResponse response = orderService.updateStatus(id, status);

        return ResponseEntity.ok(
                ApiResponse.<OrderResponse>builder()
                        .success(true)
                        .data(response)
                        .message("Operation completed successfully")
                        .timestamp(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        orderService.delete(id);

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
