package org.example.tenant.controller.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateTenantRequest {
    private String tenantCode;         // e.g. TENANT_ICICI
    private String tenantName;         // e.g. ICICI Bank
    private List<String> modules;      // e.g. ["INTERNET_BANKING", "LOAN"]
}
