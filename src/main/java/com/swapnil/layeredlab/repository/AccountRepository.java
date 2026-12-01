package com.swapnil.layeredlab.repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.swapnil.layeredlab.model.AccountEntity;

@Repository 
public class AccountRepository {
    private final ConcurrentHashMap<Long, AccountEntity> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);
    
    public AccountEntity save(AccountEntity entity){
        if(entity.getId() == null){
            long nextId = sequence.incrementAndGet();
            AccountEntity withId = new AccountEntity(
                nextId,
                entity.getHolderName(),
                entity.getEmail(),
                entity.getBalancePaise(),
                entity.isActive(),
                entity.getCreatedAt());
            storage.put(nextId, withId);
            return withId;
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    public Optional<AccountEntity> findById(Long id){
        return Optional.ofNullable(storage.get(id));
    }

    public List<AccountEntity> findAll(){
        return List.copyOf(storage.values());
    }

    public boolean deleteById(Long id){
        return storage.remove(id) != null;
    }
}
