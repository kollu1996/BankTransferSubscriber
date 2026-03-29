package com.banking.transfer.DTO;

import com.banking.transfer.Entity.TransactionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface TransactionMapper {
    public TransactionEntity transactionToEntity(Transaction transaction);
    public Transaction entityToTransaction(TransactionEntity transactionEntity);
}
