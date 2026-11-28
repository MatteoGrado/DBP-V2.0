package de.grado.backofficeservice.unit;

import de.grado.backofficeservice.component.MailBoxMapper;
import de.grado.backofficeservice.dto.CreateMailBoxEntryDTO;
import de.grado.backofficeservice.exceptions.MailBoxNotFoundException;
import de.grado.backofficeservice.model.Mailbox;
import de.grado.backofficeservice.repository.MailboxRepository;
import de.grado.backofficeservice.service.MailBoxService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MailBoxServiceTest
{
    @Mock
    private MailboxRepository mailboxRepository;

    @InjectMocks
    private MailBoxService mailboxService;

    @Test
    void missingEntryCannotBeUpdated()
    {
        UUID id = UUID.randomUUID();
        when(mailboxRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> mailboxService.updateEntry(id, new CreateMailBoxEntryDTO()))
                .isInstanceOf(MailBoxNotFoundException.class);
        verify(mailboxRepository, never()).save(any());
    }

    @Test
    void existingEntryIsUpdated() throws MailBoxNotFoundException
    {
        UUID id = UUID.randomUUID();
        Mailbox mailbox = new Mailbox();
        mailbox.setId(id);
        when(mailboxRepository.findById(id)).thenReturn(Optional.of(mailbox));
        CreateMailBoxEntryDTO update = new CreateMailBoxEntryDTO();
        update.setFirstName("New");
        update.setSubject("Updated");

        mailboxService.updateEntry(id, update);

        verify(mailboxRepository).save(mailbox);
        org.assertj.core.api.Assertions.assertThat(mailbox.getFirstName()).isEqualTo("New");
        org.assertj.core.api.Assertions.assertThat(mailbox.getSubject()).isEqualTo("Updated");
    }
}
