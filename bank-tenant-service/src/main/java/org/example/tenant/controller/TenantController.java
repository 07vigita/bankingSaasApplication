package org.example.tenant.controller;

import org.example.tenant.controller.dto.CreateTenantRequest;
import org.example.tenant.entity.Tenant;
import org.example.tenant.entity.TenantModule;
import org.example.tenant.repository.TenantModuleRepository;
import org.example.tenant.repository.TenantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tenants")
public class TenantController {

    private final TenantModuleRepository moduleRepo;
    private final TenantRepository tenantRepo;

    public TenantController(TenantModuleRepository moduleRepo, TenantRepository tenantRepo) {
        this.moduleRepo = moduleRepo;
        this.tenantRepo = tenantRepo;
    }

    //--------------------------------------
    // GET MODULES FOR LOGGED-IN TENANT
    //--------------------------------------
    @GetMapping("/my-modules")
    public List<TenantModule> getModulesForTenant(@RequestHeader("X-Tenant-Id") String tenantId) {
        return moduleRepo.findByTenantCodeAndEnabledTrue(tenantId);
    }

    //--------------------------------------
    // CREATE TENANT + MODULES
    //--------------------------------------
    @PostMapping("/create")
    public String createTenant(@RequestBody CreateTenantRequest request) {

        // Save Tenant
        Tenant tenant = new Tenant();
        tenant.setCode(request.getTenantCode());
        tenant.setName(request.getTenantName());
        tenantRepo.save(tenant);

        // Save Modules
        for (String module : request.getModules()) {
            TenantModule tm = new TenantModule();
            tm.setTenantCode(request.getTenantCode());
            tm.setModuleCode(module);
            tm.setEnabled(true);
            moduleRepo.save(tm);
        }

        return "Tenant created successfully: " + request.getTenantCode();
    }

    //--------------------------------------
    // GET ALL TENANTS
    //--------------------------------------
    @GetMapping("/all")
    public List<Tenant> getAllTenants() {
        return tenantRepo.findAll();
    }

    //--------------------------------------
    // GET TENANT BY CODE
    //--------------------------------------
    @GetMapping("/{tenantCode}")
    public Tenant getTenantByCode(@PathVariable String tenantCode) {
        return tenantRepo.findByCode(tenantCode)
                .orElseThrow(() -> new RuntimeException("Tenant not found: " + tenantCode));
    }

    //--------------------------------------
    // GET TENANT MODULES BY TENANT CODE
    //--------------------------------------
    @GetMapping("/{tenantCode}/modules")
    public List<TenantModule> getTenantModules(@PathVariable String tenantCode) {
        return moduleRepo.findByTenantCodeAndEnabledTrue(tenantCode);
    }
}
