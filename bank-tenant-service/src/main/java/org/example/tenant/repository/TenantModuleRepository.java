package org.example.tenant.repository;

import org.example.tenant.entity.TenantModule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TenantModuleRepository extends JpaRepository<TenantModule, Long> {
    List<TenantModule> findByTenantCodeAndEnabledTrue(String tenantCode);
}
