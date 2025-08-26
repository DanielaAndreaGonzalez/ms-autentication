package co.com.crediya.autentication.api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        BigDecimal baseSalary,
        String role
) {}