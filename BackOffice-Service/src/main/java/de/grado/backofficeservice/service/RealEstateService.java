package de.grado.backofficeservice.service;

import de.grado.backofficeservice.dto.request.CreateRealEstateRequest;
import de.grado.backofficeservice.dto.response.RealEstateResponseDTO;
import de.grado.backofficeservice.model.RealEstate;
import de.grado.backofficeservice.repository.RealEstateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RealEstateService
{
    private final RealEstateRepository realestateRepository;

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
        realEstate.setAddress(request.getAddress());
        realEstate.setZipCode(request.getZipCode());
        realEstate.setCity(request.getCity());
        realEstate.setFormerOwner(request.getFormerOwner());
        realEstate.setCountry(request.getCountry());
        realEstate.setPicturesUrl(request.getPicturesUrl());

        realestateRepository.save(realEstate);
    }

    private void publishCheck()
    {
    }
}
