package de.grado.backofficeservice.dto.response;

import de.grado.backofficeservice.model.CreditProcess;

import java.math.BigDecimal;
import java.util.UUID;

public record CreditProcessResponseDTO(
        UUID processId,
        String firstName,
        String lastName,
        String dateOfBirth,
        String accountNumber,
        BigDecimal creditAmount,
        String paymentLength,
        String creditType,
        String creditStatus,
        String purpose,
        String fileName
)
{
    public static CreditProcessResponseDTO from(CreditProcess process)
    {
        return new CreditProcessResponseDTO(
                process.getProcessId(),
                process.getFirstName(),
                process.getLastName(),
                process.getDateOfBirth(),
                process.getAccountNumber(),
                process.getCreditAmount(),
                process.getPaymentLength(),
                process.getCreditType(),
                process.getCreditStatus(),
                process.getPurpose(),
                process.getFileName()
        );
    }
}
