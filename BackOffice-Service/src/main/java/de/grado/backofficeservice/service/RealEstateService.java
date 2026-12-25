package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.request.CreateRealEstateRequest;
import de.grado.backofficeservice.dto.response.RealEstateResponseDTO;
import de.grado.backofficeservice.model.RealEstate;
import de.grado.backofficeservice.repository.RealEstateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RealEstateService
{
    private final RealEstateRepository realestateRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public List<RealEstateResponseDTO> listRealEstate()
    {
        log.info("list all RealEstate");
        return realestateRepository.findAll().stream()
                .map(RealEstateResponseDTO::from)
                .toList();
    }

    public Optional<RealEstateResponseDTO> getRealEstate(String name)
    {
        log.info("Gets one specific RealEstate");
        return realestateRepository.findByName(name)
                .map(RealEstateResponseDTO::from);
    }

    public void createRealEstate(CreateRealEstateRequest request)
    {
        log.info("Creates a new RealEstate");

        RealEstate realEstate = new RealEstate();

        realEstate.setName(request.getName());
        realEstate.setDescription(request.getDescription());
        realEstate.setRealEstateType(request.getRealEstateType());
        realEstate.setCreationDate(request.getCreationDate());
        realEstate.setExperationDate(request.getExperationDate());
        realEstate.setAddress(request.getAddress());
        realEstate.setZipCode(request.getZipCode());
        realEstate.setCity(request.getCity());
        realEstate.setFormerOwner(request.getFormerOwner());
        realEstate.setCountry(request.getCountry());
        realEstate.setPicturesUrl(request.getPicturesUrl());

        realestateRepository.save(realEstate);
    }

    public void publishCheck()
    {
        realestateRepository.findAll().forEach(realEstate -> {
            LocalDate creationDate = realEstate.getCreationDate();
            LocalDate expiresAt = creationDate.plusDays(5);

            if (!LocalDate.now().isBefore(expiresAt)) {
                log.info("RealEstate {} has expired", realEstate.getName());
                kafkaTemplate.send("customer-notify", realEstate);
            }
        });
    }
}
