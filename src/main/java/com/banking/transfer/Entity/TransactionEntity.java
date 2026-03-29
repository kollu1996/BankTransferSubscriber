package com.banking.transfer.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, name="AccountNumber")
    public String accountNumber;

    @Column(nullable = false, name="Amount")
    public BigDecimal amount;

    @Column(nullable = false, name="Type")
    public TransactionType type;
}
