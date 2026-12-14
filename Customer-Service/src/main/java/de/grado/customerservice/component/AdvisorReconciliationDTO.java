package de.grado.customerservice.component;

import java.util.Set;
import java.util.UUID;

public record AdvisorReconciliationDTO(
        Set<UUID> advisorIds
)
{
}
