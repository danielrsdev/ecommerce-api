package com.daniel.ecommerceapi.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CustomerResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String document;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
