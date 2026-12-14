package de.grado.backofficeservice.component;

import java.util.Set;
import java.util.UUID;

public record AdvisorReconciliationDTO(
        Set<UUID> advisorIds
)
{
}
