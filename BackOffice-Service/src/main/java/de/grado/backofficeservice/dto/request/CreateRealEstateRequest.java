package de.grado.backofficeservice.dto.request;

import jakarta.annotation.Nullable;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateRealEstateRequest
{
    @Nullable
    private String name;
    private String description;
    private String realEstateType;
    private LocalDate creationDate;
    private LocalDate experationDate;

    private String address;
    private String zipCode;
    private String city;

    private String formerOwner;
    private String country;

    @Nullable
    private String picturesUrl;
}
