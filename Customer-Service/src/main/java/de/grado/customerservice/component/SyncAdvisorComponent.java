package de.grado.customerservice.component;

import de.grado.customerservice.model.Advisor;
import de.grado.customerservice.repositorys.AdvisorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Collections;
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
    private Set<UUID> lastPublishedAdvisorIds = Collections.emptySet();

    @Scheduled(fixedRateString = "${advisor.sync.interval-ms:10000}")
    public synchronized void syncAdvisor()
    {
        Set<UUID> advisorIds = advisorRepository.findAll()
                .stream()
                .map(Advisor::getAdvisorId)
                .filter(id -> id != null)
                .collect(Collectors.toSet());

        // An empty source table is a valid initial state. Do not emit an event
        // until an advisor exists, and do not repeatedly emit the same set.
        if (advisorIds.isEmpty() || advisorIds.equals(lastPublishedAdvisorIds)) {
            return;
        }

        kafkaTemplate.send(
                "advisor.reconciliation",
                "advisor-master",
                new AdvisorReconciliationDTO(advisorIds)
        );
        lastPublishedAdvisorIds = Set.copyOf(advisorIds);
        log.info("Published advisor reconciliation for {} advisor(s)", advisorIds.size());
    }

    /**
     * The reconciliation listener in BackOffice-Service must never write to
     * its own database. It publishes missing IDs here so that this service
     * persists them using the Customer-Service datasource.
     */
    @KafkaListener(
            topics = "advisor.missing",
            groupId = "customer-advisor-reconciliation-writer"
    )
    @Transactional
    public void saveMissingAdvisors(AdvisorReconciliationDTO dto)
    {
        if (dto == null || dto.advisorIds() == null || dto.advisorIds().isEmpty()) {
            return;
        }

        Set<UUID> requestedIds = dto.advisorIds()
                .stream()
                .filter(id -> id != null)
                .collect(Collectors.toSet());

        Set<UUID> existingIds = advisorRepository.findAllById(requestedIds)
                .stream()
                .map(Advisor::getAdvisorId)
                .collect(Collectors.toSet());

        List<Advisor> missingAdvisors = requestedIds
                .stream()
                .filter(id -> !existingIds.contains(id))
                .map(id -> {
                    Advisor advisor = new Advisor();
                    advisor.setAdvisorId(id);
                    return advisor;
                })
                .toList();

        if (!missingAdvisors.isEmpty()) {
            advisorRepository.saveAll(missingAdvisors);
            log.info("Persisted {} missing advisor(s) in the Customer database", missingAdvisors.size());
        }
    }
}
