package com.daniel.ecommerceapi.service;

import com.daniel.ecommerceapi.dto.request.CustomerRequest;
import com.daniel.ecommerceapi.dto.response.CustomerResponse;
import com.daniel.ecommerceapi.entity.Customer;
import com.daniel.ecommerceapi.exception.ResourceNotFoundException;
import com.daniel.ecommerceapi.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse create(CustomerRequest request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (request.getDocument() != null && !request.getDocument().isBlank()
                && customerRepository.existsByDocument(request.getDocument())) {
            throw new IllegalArgumentException("Document already exists");
        }

        Customer customer = Customer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .document(request.getDocument())
                .active(true)
                .build();

        return mapToResponse(customerRepository.save(customer));
    }

    public Page<CustomerResponse> findAll(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public CustomerResponse findById(Long id) {
        return mapToResponse(findCustomerById(id));
    }

    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = findCustomerById(id);

        if (!customer.getEmail().equals(request.getEmail())
                && customerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (request.getDocument() != null && !request.getDocument().isBlank()) {
            boolean documentChanged = customer.getDocument() == null
                    || !customer.getDocument().equals(request.getDocument());

            if (documentChanged && customerRepository.existsByDocument(request.getDocument())) {
                throw new IllegalArgumentException("Document already exists");
            }
        }

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setDocument(request.getDocument());

        return mapToResponse(customerRepository.save(customer));
    }

    public void delete(Long id) {
        Customer customer = findCustomerById(id);
        customer.setActive(false);
        customerRepository.save(customer);
    }

    private Customer findCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }

    private CustomerResponse mapToResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .document(customer.getDocument())
                .active(customer.getActive())
                .createdAt(customer.getCreatedAt())
                .updatedAt(customer.getUpdatedAt())
                .build();
    }
}
