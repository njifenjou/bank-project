package com.bank_api.bank_api.transaction.entity;

import com.bank_api.bank_api.account.entity.Account;
import com.bank_api.bank_api.enums.TransactionStatus;
import com.bank_api.bank_api.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 28)
    private TransactionType transactionType;
    @Column(nullable = false)
    private LocalDate transactionDate=LocalDate.now();
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    private String sourceAccount;
    private String destinationAccount;

}
