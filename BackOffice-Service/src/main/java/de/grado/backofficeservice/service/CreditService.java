package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.StartProcessDTO;
import de.grado.backofficeservice.model.CreditProcess;
import de.grado.backofficeservice.repository.CreditProcessRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreditService
{
    private final CreditProcessRepository creditProcessRepository;
    private final WebClient webClient;


    //TODO: When a specific file got load up parse it threw a method ta upload via name
    //TODO: For Download the same I get the name pare it threw to download and done
    @Transactional
    public void createCreditProcess(StartProcessDTO startProcessDTO)
    {
        StartProcessDTO customer = getCustomer(startProcessDTO.getAccountNumber());
        CreditProcess creditProcess = new CreditProcess();

        creditProcess.setAccountNumber(startProcessDTO.getAccountNumber());
        creditProcess.setFirstName(startProcessDTO.getFirstName());
        creditProcess.setLastName(startProcessDTO.getLastName());
        creditProcess.setDateOfBirth(startProcessDTO.getDateOfBirth());
        creditProcess.setCreditAmount(startProcessDTO.getCreditAmount());
        creditProcess.setCreditStatus(startProcessDTO.getCreditStatus());
        creditProcess.setCreditType(startProcessDTO.getCreditType());
        creditProcess.setPurpose(startProcessDTO.getPurpose());
        creditProcess.setPaymentLength(startProcessDTO.getPaymentLength());

        creditProcessRepository.save(creditProcess);
    }

    public StartProcessDTO getCustomer(String accountNumber)
    {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/customer/getCustomer/credit/{accountNumber}")
                        .build(accountNumber))
                .retrieve()
                .bodyToMono(StartProcessDTO.class)
                .switchIfEmpty(Mono.error(
                        new IllegalStateException("Customer response is empty")))
                .block(Duration.ofSeconds(5));
    }

    public void uploadFile()
    {
    }

    public void downloadFile()
    {
    }
}
