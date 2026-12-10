package de.grado.customerservice.component;

import de.grado.customerservice.model.Advisor;
import de.grado.customerservice.repositorys.AdvisorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SyncAdvisorComponent
{
    private final AdvisorRepository advisorRepository;
    private final KafkaTemplate<String, AdvisorReconciliationDTO> kafkaTemplate;

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.DAYS)
    public void syncAdvisor()
    {
        Set<UUID> advisorIds = advisorRepository.findAll()
                .stream()
                .map(Advisor::getAdvisorId)
                .collect(Collectors.toSet());

        kafkaTemplate.send(
                "advisor.reconciliation",
                "advisor-master",
                new AdvisorReconciliationDTO(advisorIds)
        );
    }
}
