package com.daniel.ecommerceapi.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Items are required")
    @Valid
    private List<OrderItemRequest> items;

    private String shippingAddress;
}