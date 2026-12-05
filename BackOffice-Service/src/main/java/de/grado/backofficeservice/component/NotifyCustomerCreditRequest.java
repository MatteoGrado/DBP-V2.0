package de.grado.backofficeservice.component;

import de.grado.backofficeservice.repository.CreditProcessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class NotifyCustomerCreditRequest
{
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final CreditProcessRepository creditProcessRepository;

    @Scheduled(fixedRate = 10, timeUnit = TimeUnit.MINUTES)
    public void notifyCustomerCreditRequest()
    {
        creditProcessRepository.findAll()
                .stream()
                .filter(process -> Objects.equals(process.getCreditStatus(), "Approved"))
                .forEach(process -> kafkaTemplate.send("credit_Request", process));
    }
}
