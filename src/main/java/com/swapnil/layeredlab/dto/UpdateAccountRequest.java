package com.swapnil.layeredlab.dto;

public record UpdateAccountRequest(
        String holderName,
        String email,
        long balanceRupees) {
}
