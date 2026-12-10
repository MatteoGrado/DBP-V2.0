package de.grado.backofficeservice.component;

import de.grado.backofficeservice.model.Advisor;
import de.grado.backofficeservice.repository.AdvisorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class SyncAdvisorComponent
{
    private final AdvisorRepository advisorRepository;
    private final KafkaTemplate<String, AdvisorReconciliationDTO> kafkaTemplate;

    @KafkaListener(
            topics = "advisor.reconciliation",
            groupId = "customer-advisor-reconciliation"
    )
    @Transactional
    public void checkAdvisorTable(AdvisorReconciliationDTO dto)
    {
        if (dto == null || dto.advisorIds() == null) {
            log.warn("Ignoring advisor reconciliation without advisor ids");
            return;
        }

        Set<UUID> masterIds = Set.copyOf(dto.advisorIds());

        Set<UUID> localIds = advisorRepository.findAll()
                .stream()
                .map(Advisor::getAdvisorId)
                .filter(id -> id != null)
                .collect(Collectors.toSet());

        if (masterIds.equals(localIds)) {
            log.info("Advisor tables are consistent");
            return;
        }

        Set<UUID> missing = new HashSet<>(masterIds);
        missing.removeAll(localIds);

        Set<UUID> obsolete = new HashSet<>(localIds);
        obsolete.removeAll(masterIds);

        log.warn("Advisor table is inconsistent. Missing advisors: {}, obsolete advisors: {}", missing, obsolete);

        if (!missing.isEmpty()) {
            kafkaTemplate.send(
                    "advisor.missing",
                    "advisor-reconciliation",
                    new AdvisorReconciliationDTO(missing)
            );
        }
    }
}
