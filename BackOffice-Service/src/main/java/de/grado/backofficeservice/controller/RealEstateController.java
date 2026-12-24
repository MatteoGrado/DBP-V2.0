package de.grado.backofficeservice.controller;

import de.grado.backofficeservice.dto.request.CreateRealEstateRequest;
import de.grado.backofficeservice.dto.response.RealEstateResponseDTO;
import de.grado.backofficeservice.service.RealEstateService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/realestate")
@RequiredArgsConstructor
public class RealEstateController
{
    private final RealEstateService realEstateService;

    @Operation(summary = "Create Realestate", description = "Create the Realestate in db")
    @PostMapping("/createRealEstate")
    public ResponseEntity<Void> createRealEstate(CreateRealEstateRequest request)
    {
        realEstateService.createRealEstate(request);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "List all Realestates", description = "This gives a list of all listed realestates")
    @GetMapping("/listAllRealEstate")
    public ResponseEntity<List<RealEstateResponseDTO>> listRealEstate()
    {
        return ResponseEntity.ok(realEstateService.listRealEstate());
    }

    @Operation(summary = "Get Specific Realestate", description = "Get one specific realestate by name")
    @GetMapping("/getRealestate/{name}")
    public ResponseEntity<RealEstateResponseDTO> getRealEstate(String name)
    {
        return ResponseEntity.of(realEstateService.getRealEstate(name));
    }
}
