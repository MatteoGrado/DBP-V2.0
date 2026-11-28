package de.grado.backofficeservice.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class StartProcessDTO
{
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String dateOfBirth;

    @NotBlank
    private String accountNumber;

    @NotBlank
    private BigDecimal creditAmount;

    @NotBlank
    private String paymentLength;

    @NotBlank
    private String creditType;

    @NotBlank
    private String creditStatus;

    @NotBlank
    private String purpose;

    @Nullable
    private String fileName;
}
