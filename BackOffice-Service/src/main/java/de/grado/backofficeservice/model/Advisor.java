package de.grado.backofficeservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "advisor")
@Data
public class Advisor
{
    @Id
    private UUID advisorId;

    private String advisorName;
    private String advisorEmail;
    private String advisorPhone;

    private String customerRange;
    private String role;
}
