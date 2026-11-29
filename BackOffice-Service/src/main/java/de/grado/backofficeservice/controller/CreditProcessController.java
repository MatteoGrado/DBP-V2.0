package de.grado.backofficeservice.controller;

import de.grado.backofficeservice.dto.StartProcessDTO;
import de.grado.backofficeservice.model.CreditProcess;
import de.grado.backofficeservice.service.CreditService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/credit")
@RequiredArgsConstructor
@Slf4j
public class CreditProcessController
{
    private final CreditService creditService;

    @Operation(summary = "Returns all processes", description = "This route returns all credit processes")
    @GetMapping("/getcreditProcessList")
    public List<CreditProcess> getAllCreditProcesses()
    {
        log.info("Getting all credit processes");
        return creditService.getAllCreditProcesses();
    }

    @Operation(summary = "Updates CreditProcess", description = "This method edit any part of the processes")
    @PutMapping("/updateCreditProcess/{accountNumber}")
    public void updateCreditProcess(@PathVariable String accountNumber, @RequestBody StartProcessDTO startProcessDTO)
    {
        log.info("Updating credit process");
        creditService.updateCreditProcess(accountNumber, startProcessDTO);
    }

    //Add methode to close a CreditProcess
}
