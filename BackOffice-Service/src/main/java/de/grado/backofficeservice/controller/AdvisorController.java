package de.grado.backofficeservice.controller;

import de.grado.backofficeservice.dto.CreateAdvisorRequest;
import de.grado.backofficeservice.model.Advisor;
import de.grado.backofficeservice.service.AdvisorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/advisor")
@RequiredArgsConstructor
@Slf4j
public class AdvisorController
{
    private final AdvisorService advisorService;

    @GetMapping("/getAdvisorList")
    public ResponseEntity<List<Advisor>> getAdvisorList()
    {
        log.info("Returning list of advisors");
        return ResponseEntity.ok(advisorService.getAdvisorList());
    }

    @GetMapping("/getAdvisor/{advisorId}")
    public ResponseEntity<Optional<Advisor>> getAdvisor(@PathVariable UUID advisorId)
    {
        log.info("Returning advisor {}", advisorId);
        return ResponseEntity.ok(advisorService.getAdvisorById(advisorId));
    }

    @PostMapping("/createAdvisor")
    public ResponseEntity<String> createAdvisor(@RequestBody CreateAdvisorRequest createAdvisorRequest)
    {
        advisorService.createAdvisor(createAdvisorRequest);
        return ResponseEntity.ok("Advisor created");
    }
}
