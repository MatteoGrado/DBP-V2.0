package de.grado.backofficeservice.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "realestate")
@Data
public class RealEstate
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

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
