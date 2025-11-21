package org.example.operations.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tenantId;       // TENANT_ICICI, TENANT_SBI
    private String accountNumber;
    private String customerName;
    private BigDecimal balance;
}
