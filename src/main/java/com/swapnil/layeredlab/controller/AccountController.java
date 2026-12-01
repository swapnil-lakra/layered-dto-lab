package com.swapnil.layeredlab.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swapnil.layeredlab.dto.AccountResponse;
import com.swapnil.layeredlab.dto.CreateAccountRequest;
import com.swapnil.layeredlab.dto.UpdateAccountRequest;
import com.swapnil.layeredlab.service.AccountService;

@RestController 
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping 
    public ResponseEntity<AccountResponse> create(@RequestBody CreateAccountRequest request){
        if(request == null || request.holderName() == null
           || request.holderName().isBlank()
           || request.email() == null || request.email().isBlank()){
            return ResponseEntity.badRequest().build();
           }
        
        AccountResponse created = accountService.createAccount(request);
        URI location = URI.create("/api/accounts/"+created.id());

        return ResponseEntity.created(location).body(created);
    }

    @GetMapping 
    public ResponseEntity<List<AccountResponse>> list(){
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable Long id){
        return accountService.getAccountById(id)
               .map(ResponseEntity::ok)
               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> update(@PathVariable  Long id, @RequestBody UpdateAccountRequest request){
        if(request == null 
        || request.holderName() == null || request.holderName().isBlank()
        || request.email() == null || request.email().isBlank()){
            return ResponseEntity.badRequest().build();
        }
        return accountService.updateAccount(id, request)
               .map(ResponseEntity::ok)
               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        boolean deleted = accountService.deleteAccount(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
