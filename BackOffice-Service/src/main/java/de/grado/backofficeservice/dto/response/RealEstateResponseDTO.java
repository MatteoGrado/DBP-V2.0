package de.grado.backofficeservice.dto.response;

import de.grado.backofficeservice.model.RealEstate;

import java.time.LocalDate;
import java.util.UUID;

public record RealEstateResponseDTO(
        UUID id,
        String name,
        String description,
        LocalDate creationDate,
        LocalDate experationDate,
        String address,
        String zipCode,
        String city,
        String formerOwner,
        String country,
        String picturesUrl
)
{
    public static RealEstateResponseDTO from(RealEstate realEstate)
    {
        return new RealEstateResponseDTO(
                realEstate.getId(),
                realEstate.getName(),
                realEstate.getDescription(),
                realEstate.getCreationDate(),
                realEstate.getExperationDate(),
                realEstate.getAddress(),
                realEstate.getZipCode(),
                realEstate.getCity(),
                realEstate.getFormerOwner(),
                realEstate.getCountry(),
                realEstate.getPicturesUrl()
        );
    }
}
