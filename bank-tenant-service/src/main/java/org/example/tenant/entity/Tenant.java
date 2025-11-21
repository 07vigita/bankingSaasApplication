package org.example.tenant.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;  // TENANT_ICICI, TENANT_SBI

    private String name;  // ICICI Bank, SBI

}
