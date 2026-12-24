package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.CreateAdvisorRequest;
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

    public List<Advisor> getAdvisorList()
    {
        log.info("Getting all advisors");
        return advisorRepository.findAll();
    }

    public Optional<Advisor> getAdvisorById(UUID advisorId)
    {
        log.info("Getting advisor with id: {}", advisorId);
        return advisorRepository.findById(advisorId);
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
