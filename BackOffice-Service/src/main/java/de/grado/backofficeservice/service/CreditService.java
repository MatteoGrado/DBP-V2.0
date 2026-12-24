package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.request.StartProcessDTO;
import de.grado.backofficeservice.dto.response.CreditProcessResponseDTO;
import de.grado.backofficeservice.model.ClosedCreditProcess;
import de.grado.backofficeservice.model.CreditProcess;
import de.grado.backofficeservice.repository.ClosedCreditProcessRepository;
import de.grado.backofficeservice.repository.CreditProcessRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreditService
{
    private final CreditProcessRepository creditProcessRepository;
    private final WebClient webClient;
    private final ClosedCreditProcessRepository closedCreditProcessRepository;

    public List<CreditProcessResponseDTO> getAllCreditProcesses()
    {
        log.info("Getting all credit processes");
        return creditProcessRepository.findAll().stream()
                .map(CreditProcessResponseDTO::from)
                .toList();
    }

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

        creditProcess.setFileName(
                Optional.ofNullable(startProcessDTO.getFileName())
                        .map(MultipartFile::getOriginalFilename)
                        .orElse(null)
        );

        uploadFile(startProcessDTO.getFileName());

        creditProcessRepository.save(creditProcess);
    }

    @Transactional
    public void updateCreditProcess(String accountNumber, StartProcessDTO startProcessDTO)
    {
        CreditProcess process = Optional.ofNullable(creditProcessRepository.findByAccountNumber(accountNumber))
                .orElseThrow(() -> new IllegalStateException(
                        "Credit process with account number " + accountNumber + " was not found"));

        setIfProvided(startProcessDTO.getFirstName(), process::setFirstName);
        setIfProvided(startProcessDTO.getLastName(), process::setLastName);
        setIfProvided(startProcessDTO.getDateOfBirth(), process::setDateOfBirth);
        setIfProvided(startProcessDTO.getAccountNumber(), process::setAccountNumber);
        if (startProcessDTO.getCreditAmount() != null) {
            process.setCreditAmount(startProcessDTO.getCreditAmount());
        }
        setIfProvided(startProcessDTO.getPaymentLength(), process::setPaymentLength);
        setIfProvided(startProcessDTO.getCreditType(), process::setCreditType);
        setIfProvided(startProcessDTO.getCreditStatus(), process::setCreditStatus);
        setIfProvided(startProcessDTO.getPurpose(), process::setPurpose);

        MultipartFile file = startProcessDTO.getFileName();
        if (file != null && !file.isEmpty()) {
            process.setFileName(file.getOriginalFilename());
            uploadFile(file);
        }

        creditProcessRepository.save(process);
    }

    @Transactional
    public void closeCreditProcess(String accountNumber)
    {
        CreditProcess process = Optional.ofNullable(creditProcessRepository.findByAccountNumber(accountNumber))
                .orElseThrow(() -> new IllegalStateException(
                        "Credit process with account number " + accountNumber + " was not found"));

        ClosedCreditProcess closedCreditProcess = new ClosedCreditProcess();
        closedCreditProcess.setCreditProcess(process);
        closedCreditProcessRepository.save(closedCreditProcess);
        creditProcessRepository.delete(process);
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

    private void setIfProvided(String value, java.util.function.Consumer<String> setter)
    {
        if (value != null && !value.isBlank()) {
            setter.accept(value);
        }
    }

    public void uploadFile(MultipartFile file)
    {
        if (file == null || file.isEmpty()) {
            log.error("File is missing or empty");
            throw new IllegalArgumentException("File is missing or Empty");
        }
        //TODO: upload onto aws s3
    }
}
