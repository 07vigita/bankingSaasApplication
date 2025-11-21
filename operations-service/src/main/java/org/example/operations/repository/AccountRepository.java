package org.example.operations.repository;

import org.example.operations.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByTenantId(String tenantId);
}
