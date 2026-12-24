package de.grado.backofficeservice.dto.response;

import de.grado.backofficeservice.model.Advisor;

import java.util.UUID;

public record AdvisorResponseDTO(
        UUID advisorId,
        String advisorName,
        String advisorEmail,
        String advisorPhone,
        String customerRange,
        String advisorType,
        String role
)
{
    public static AdvisorResponseDTO from(Advisor advisor)
    {
        return new AdvisorResponseDTO(
                advisor.getAdvisorId(),
                advisor.getAdvisorName(),
                advisor.getAdvisorEmail(),
                advisor.getAdvisorPhone(),
                advisor.getCustomerRange(),
                advisor.getAdvisorType(),
                advisor.getRole()
        );
    }
}
