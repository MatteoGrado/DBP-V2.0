package de.grado.backofficeservice.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "advisor")
@Data
public class Advisor
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID advisorId;

    private String advisorName;
    private String advisorEmail;
    private String advisorPhone;

    private String customerRange;
    private String advisorType;
    private String role;
}
