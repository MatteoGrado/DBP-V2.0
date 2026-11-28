package de.grado.backofficeservice.integration;

import de.grado.backofficeservice.config.TestSecurityConfiguration;
import de.grado.backofficeservice.model.Mailbox;
import de.grado.backofficeservice.repository.MailboxRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestSecurityConfiguration.class)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:backoffice-mailbox-test;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.cloud.consul.enabled=false",
        "spring.cloud.consul.discovery.enabled=false",
        "spring.kafka.bootstrap-servers=localhost:19092",
        "spring.data.redis.repositories.enabled=false",
        "spring.data.redis.host=localhost",
        "spring.data.redis.port=16379",
        "keycloak.client-secret=test-client-secret"
})
class MailboxControllerIntegrationTest
{
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MailboxRepository mailboxRepository;

    @BeforeEach
    void cleanDatabase()
    {
        mailboxRepository.deleteAll();
    }

    @Test
    void authenticatedCallerCanListMailboxEntries() throws Exception
    {
        Mailbox mailbox = new Mailbox();
        mailbox.setId(UUID.randomUUID());
        mailbox.setFirstName("Matteo");
        mailbox.setSubject("Question");
        mailboxRepository.save(mailbox);

        mockMvc.perform(get("/api/mailbox/getMailBoxEntryList")
                        .with(jwt()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$['List of all Mailbox entries'][0].firstName").value("Matteo"));
    }

    @Test
    void anonymousCallerIsRejected() throws Exception
    {
        mockMvc.perform(get("/api/mailbox/getMailBoxEntryList"))
                .andExpect(status().isUnauthorized());
    }
}
