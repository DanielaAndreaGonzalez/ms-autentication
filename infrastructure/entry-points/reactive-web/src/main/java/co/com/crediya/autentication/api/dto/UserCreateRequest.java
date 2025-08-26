package co.com.crediya.autentication.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record UserCreateRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank @Email String email,
        String identityDocument,
        String phone,
        @NotNull @DecimalMin(value="0.0") @DecimalMax(value="15000000.0")
        BigDecimal baseSalary
) {}
