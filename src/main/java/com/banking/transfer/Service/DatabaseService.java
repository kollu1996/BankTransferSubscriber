package com.banking.transfer.Service;

import com.banking.transfer.DTO.Transaction;
import com.banking.transfer.DTO.TransactionMapper;
import com.banking.transfer.Entity.TransactionEntity;
import com.banking.transfer.Entity.TransactionType;
import com.banking.transfer.Repository.TransactionRepo;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class DatabaseService {

    private final TransactionRepo transactionRepo;
    private final TransactionMapper transactionMapper;

    public DatabaseService(TransactionRepo transactionRepo, TransactionMapper transactionMapper){
        this.transactionMapper = transactionMapper;
        this.transactionRepo = transactionRepo;
    }

    @Transactional
    public void withDrawMoney(Transaction transaction){

        try {
            Optional<TransactionEntity> accountObj = transactionRepo.findByAccountNumber(transaction.accountNumber());
            if(accountObj.isPresent()){
                BigDecimal currentAmount = accountObj.get().amount;
                if(currentAmount.compareTo(transaction.amount()) > 0){
                    accountObj.get().amount = currentAmount.subtract(transaction.amount());
                }
                else{
                    throw new Exception("Withdrawl amount is less than current amount");
                }
            }
        }
        catch (Exception ex){
            System.out.println("Exception in withdrawing money: "+ex.getMessage());
        }
        System.out.println("Successful in withdrawing money");
    }


    @Transactional
    public void depositMoney(Transaction transaction){
        try {
           TransactionEntity entity = transactionMapper.transactionToEntity(transaction);
            transactionRepo.save(entity);
        }
        catch (Exception ex){
            System.out.println("Exception in depositing money: "+ex.getMessage());
        }
        System.out.println("Successful in depositing money");
    }

    @Transactional
    public Transaction viewAccount(String accountNumber){
        try {
            TransactionEntity entity = transactionRepo.findByAccountNumber(accountNumber)
                    .orElseThrow(() -> new RuntimeException("Cannot find account: " + accountNumber));

            return transactionMapper.entityToTransaction(entity);
        } catch (Exception ex) {
            System.out.println("Exception while viewing account: " + ex.getMessage());
            throw ex;
        }
    }


}
