package com.bank_api.bank_api.account.entity;

import com.bank_api.bank_api.auth_users.entity.User;
import com.bank_api.bank_api.enums.AccountStatus;
import com.bank_api.bank_api.enums.AccountType;
import com.bank_api.bank_api.enums.Currency;
import com.bank_api.bank_api.transaction.entity.Transaction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "account")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 15)
    private String accountNumber;
@Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance=BigDecimal.ZERO;
@Enumerated(EnumType.STRING)
@Column(nullable = false)
private AccountType accountType;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private User user;

@Enumerated(EnumType.STRING)
private Currency currency;

@Enumerated(EnumType.STRING)
private AccountStatus status;

@OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
private List<Transaction>   transactions = new ArrayList<>();
private LocalDateTime closedAt;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;

}
