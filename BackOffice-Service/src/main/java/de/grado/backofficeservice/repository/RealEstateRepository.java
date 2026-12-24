package de.grado.backofficeservice.repository;

import de.grado.backofficeservice.model.RealEstate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RealEstateRepository extends JpaRepository<RealEstate, UUID>
{
    Optional<RealEstate> findByName(String name);
}
