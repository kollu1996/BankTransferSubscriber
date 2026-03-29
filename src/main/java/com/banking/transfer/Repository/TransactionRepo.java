package com.banking.transfer.Repository;

import com.banking.transfer.DTO.Transaction;
import com.banking.transfer.Entity.TransactionEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface TransactionRepo extends JpaRepository<TransactionEntity, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    public Optional<TransactionEntity> findByAccountNumber(String accountNumber);
}
