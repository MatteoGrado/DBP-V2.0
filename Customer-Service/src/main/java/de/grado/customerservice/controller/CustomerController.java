package de.grado.customerservice.controller;

import de.grado.customerservice.dto.request.CreateCustomerRequest;
import de.grado.customerservice.dto.request.CustomerComplianceDTO;
import de.grado.customerservice.model.Customer;
import de.grado.customerservice.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
@Slf4j
public class CustomerController
{
    private final CustomerService customerService;

    @GetMapping("/getCustomerList")
    public ResponseEntity<List<Customer>> getCustomerList()
    {
        List<Customer> customers = customerService.getCustomerList();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/getCustomer/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable UUID id)
    {
        return customerService.findCustomer(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/createUser")
    public ResponseEntity<String> createCustomer(@RequestBody CreateCustomerRequest request)
    {
        customerService.createCustomer(request);
        return ResponseEntity.ok("Customer created successfully");
    }

    @PostMapping("/authenticateCustomer")
    public ResponseEntity<String> authenticateCustomer(@RequestParam("file") MultipartFile file) throws IOException, InterruptedException
    {
        Optional<Customer> authenticatedCustomer = customerService.authenticateCustomer(file);
        return authenticatedCustomer.map(customer -> ResponseEntity.ok("Customer authenticated with id "
                + customer.getId())).orElseGet(() -> ResponseEntity.status(401).body("Customer authentication failed"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Optional<Customer>> updateCustomer(@PathVariable UUID id, @RequestBody CreateCustomerRequest request)
    {
        Optional<Customer> updatedCustomer = customerService.updateCustomer(id, request);
        log.info("Updated customer with {} ", id);
        return ResponseEntity.ok(updatedCustomer);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable UUID id)
    {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }

    @Operation(summary = "Finds data about a customer with his id", description = "Finds specific data about an specified customer")
    @GetMapping("/getCustomer/notify/{id}")
    public CustomerComplianceDTO getCustomerNotify(@PathVariable UUID id) throws Exception
    {
        log.info("Returned Customer Information");
        return customerService.getCustomerForCompliance(id);
    }

    @Operation(summary = "Returns Customer", description = "Returns the Customer by accountNumber")
    @GetMapping("/getCustomer/credit/{accountNumber}")
    public Customer getCustomerCredit(@PathVariable String accountNumber)
    {
        log.info("Returned Customer with account {}", accountNumber);
        return customerService.getCustomerByAccount(accountNumber);
    }
}
