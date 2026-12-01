package com.swapnil.layeredlab.dto;

public record CreateAccountRequest(
        String holderName,
        String email,
        long initialDepositRupees) {
}
