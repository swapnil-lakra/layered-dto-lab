package com.swapnil.layeredlab.dto;

import com.swapnil.layeredlab.model.AccountEntity;

public record AccountResponse(
    Long id,
    String holderName,
    String email,
    long balanceRupees) {
    
    public static AccountResponse fromEntity(AccountEntity entity){
        return new AccountResponse(
            entity.getId(),
            entity.getHolderName(),
            entity.getEmail(),
            entity.getBalancePaise() / 100);
    }
}
