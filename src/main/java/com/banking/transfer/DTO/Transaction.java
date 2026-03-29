package com.banking.transfer.DTO;

import com.banking.transfer.Entity.TransactionType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

public record Transaction(String accountNumber, BigDecimal amount, TransactionType type) {
}
