package de.grado.backofficeservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "clsed_crdit_process")
@Data
public class ClosedCreditProcess
{
    @Id
    private UUID id;

    @OneToOne(optional = false)
    @JoinColumn(name = "credit_process_id", nullable = false, unique = true)
    private CreditProcess creditProcess;
}
