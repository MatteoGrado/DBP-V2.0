package de.grado.backofficeservice.dto.request;

import lombok.Data;

@Data
public class CreateAdvisorRequest
{
    private String advisorName;
    private String advisorEmail;
    private String advisorPhone;

    private String customerRange;
    private String advisorType;
    private String role;
}
