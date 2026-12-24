package de.grado.backofficeservice.dto.response;

import de.grado.backofficeservice.model.TempTransaction;

import java.math.BigDecimal;
import java.util.UUID;

public record TempTransactionResponseDTO(
        UUID transactionId,
        UUID customerId,
        String fromName,
        String fromIban,
        String fromBic,
        BigDecimal amount,
        String fromCountry,
        String toCountry,
        String toName,
        String toIban,
        String toBic
)
{
    public static TempTransactionResponseDTO from(TempTransaction transaction)
    {
        return new TempTransactionResponseDTO(
                transaction.getTransactionId(),
                transaction.getCustomerId(),
                transaction.getFromName(),
                transaction.getFromIban(),
                transaction.getFromBic(),
                transaction.getAmount(),
                transaction.getFromCountry(),
                transaction.getToCountry(),
                transaction.getToName(),
                transaction.getToIban(),
                transaction.getToBic()
        );
    }
}
