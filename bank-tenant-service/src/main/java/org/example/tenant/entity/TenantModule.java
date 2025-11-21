package org.example.tenant.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TenantModule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tenantCode;   // TENANT_ICICI, TENANT_SBI
    private String moduleCode;   // INTERNET_BANKING, LOAN, INSURANCE

    private boolean enabled = true;
}
