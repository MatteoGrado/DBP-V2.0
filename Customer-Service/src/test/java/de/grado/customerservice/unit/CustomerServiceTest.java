package de.grado.customerservice.unit;

import de.grado.customerservice.dto.request.CreateCustomerRequest;
import de.grado.customerservice.model.Customer;
import de.grado.customerservice.repositorys.AdvisorRepository;
import de.grado.customerservice.repositorys.CustomerRepository;
import de.grado.customerservice.service.CustomerService;
import de.grado.customerservice.service.OcrService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest
{
    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private AdvisorRepository advisorRepository;

    @Mock
    private OcrService ocrService;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void createCustomerStoresCustomer()
    {
        when(customerRepository.save(any(Customer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        customerService.createCustomer(request());

        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void findsCustomerById()
    {
        UUID customerId = UUID.randomUUID();
        Customer customer = new Customer();
        customer.setId(customerId);
        when(customerRepository.findById(customerId)).thenReturn(java.util.Optional.of(customer));

        assertSame(customer, customerService.findCustomer(customerId).orElseThrow());
    }

    @Test
    void deletesCustomerById()
    {
        UUID customerId = UUID.randomUUID();

        customerService.deleteCustomer(customerId);

        verify(customerRepository).deleteById(customerId);
    }

    private static CreateCustomerRequest request()
    {
        CreateCustomerRequest request = new CreateCustomerRequest();
        request.setFirstName("Matteo");
        request.setLastName("Grado");
        request.setDateOfBirth("2003-10-18");
        return request;
    }
}
