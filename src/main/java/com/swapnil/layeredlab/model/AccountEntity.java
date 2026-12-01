package com.swapnil.layeredlab.model;

import java.time.Instant;

public class AccountEntity {
    private final Long id;
    private String holderName;
    private String email;
    private long balancePaise;
    private boolean active;
    private final Instant createdAt;

    public AccountEntity(
            Long id,
            String holderName,
            String email,
            long balancePaise,
            boolean active,
            Instant createdAt) {
        this.id = id;
        this.holderName = holderName;
        this.email = email;
        this.balancePaise = balancePaise;
        this.active = active;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getBalancePaise() {
        return balancePaise;
    }

    public void setBalancePaise(long balancePaise) {
        this.balancePaise = balancePaise;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
