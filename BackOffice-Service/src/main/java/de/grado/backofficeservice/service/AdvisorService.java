package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.request.CreateAdvisorRequest;
import de.grado.backofficeservice.dto.response.AdvisorResponseDTO;
import de.grado.backofficeservice.model.Advisor;
import de.grado.backofficeservice.repository.AdvisorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdvisorService
{
    private final AdvisorRepository advisorRepository;

    public List<AdvisorResponseDTO> getAdvisorList()
    {
        log.info("Getting all advisors");
        return advisorRepository.findAll().stream()
                .map(AdvisorResponseDTO::from)
                .toList();
    }

    public Optional<AdvisorResponseDTO> getAdvisorById(UUID advisorId)
    {
        log.info("Getting advisor with id: {}", advisorId);
        return advisorRepository.findById(advisorId)
                .map(AdvisorResponseDTO::from);
    }

    @Transactional
    public void createAdvisor(CreateAdvisorRequest createAdvisorRequest)
    {
        Advisor advisor = new Advisor();

        advisor.setAdvisorName(createAdvisorRequest.getAdvisorName());
        advisor.setAdvisorEmail(createAdvisorRequest.getAdvisorEmail());
        advisor.setAdvisorPhone(createAdvisorRequest.getAdvisorPhone());
        advisor.setCustomerRange(createAdvisorRequest.getCustomerRange());
        advisor.setAdvisorType(createAdvisorRequest.getAdvisorType());
        advisor.setRole(createAdvisorRequest.getRole());

        advisorRepository.save(advisor);
    }
}
