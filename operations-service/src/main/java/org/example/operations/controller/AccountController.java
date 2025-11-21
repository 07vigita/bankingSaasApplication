package org.example.operations.controller;

import org.example.operations.entity.Account;
import org.example.operations.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/operations/accounts")
public class AccountController {

    private final AccountRepository repo;

    public AccountController(AccountRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Account> list(@RequestHeader("X-Tenant-Id") String tenantId) {
        return repo.findByTenantId(tenantId);
    }

    @PostMapping
    public Account create(@RequestHeader("X-Tenant-Id") String tenantId,
                          @RequestBody Account account) {
        account.setTenantId(tenantId);
        return repo.save(account);
    }
}
