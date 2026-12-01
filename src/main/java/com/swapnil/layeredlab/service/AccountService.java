package com.swapnil.layeredlab.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.swapnil.layeredlab.dto.AccountResponse;
import com.swapnil.layeredlab.dto.CreateAccountRequest;
import com.swapnil.layeredlab.dto.UpdateAccountRequest;
import com.swapnil.layeredlab.model.AccountEntity;
import com.swapnil.layeredlab.repository.AccountRepository;

@Service 
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    public AccountResponse createAccount(CreateAccountRequest request){
        long initialPaise = Math.max(0L, request.initialDepositRupees()) * 100L;
        AccountEntity entity = new AccountEntity(
            null, 
            request.holderName().trim(), 
            request.email().trim().toLowerCase(), 
            initialPaise, 
            true, 
            Instant.now());
        AccountEntity saved = accountRepository.save(entity);
        return AccountResponse.fromEntity(saved);
    }

    public List<AccountResponse> getAllAccounts(){
        return accountRepository.findAll().stream()
               .map(AccountResponse::fromEntity)
               .toList();
    }

    public Optional<AccountResponse> getAccountById(Long id){
        return accountRepository.findById(id)
               .map(AccountResponse::fromEntity);
    }

    public Optional<AccountResponse> updateAccount(Long id, UpdateAccountRequest request){
        return accountRepository.findById(id).map(existing -> {
            existing.setHolderName(request.holderName().trim());
            existing.setEmail(request.email().trim().toLowerCase());
            existing.setBalancePaise(Math.max(0L, request.balanceRupees()) * 100L);

            AccountEntity saved = accountRepository.save(existing);
            return AccountResponse.fromEntity(saved);
        });
    }

    public boolean deleteAccount(Long id){
        return accountRepository.deleteById(id);
    }
}
