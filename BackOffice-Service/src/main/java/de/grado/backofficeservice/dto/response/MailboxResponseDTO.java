package de.grado.backofficeservice.dto.response;

import de.grado.backofficeservice.model.Mailbox;

import java.util.UUID;

public record MailboxResponseDTO(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String subject,
        String body,
        String fileUrl
)
{
    public static MailboxResponseDTO from(Mailbox mailbox)
    {
        return new MailboxResponseDTO(
                mailbox.getId(),
                mailbox.getFirstName(),
                mailbox.getLastName(),
                mailbox.getEmail(),
                mailbox.getSubject(),
                mailbox.getBody(),
                mailbox.getFileUrl()
        );
    }
}
