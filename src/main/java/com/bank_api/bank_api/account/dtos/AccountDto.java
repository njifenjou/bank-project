package com.bank_api.bank_api.account.dtos;

import com.bank_api.bank_api.auth_users.dtos.UserDto;
import com.bank_api.bank_api.auth_users.entity.User;
import com.bank_api.bank_api.enums.AccountStatus;
import com.bank_api.bank_api.enums.AccountType;
import com.bank_api.bank_api.enums.Currency;
import com.bank_api.bank_api.transaction.dtos.TransactionDto;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private AccountType accountType;
    @JsonBackReference
    private UserDto user;
    private Currency currency;
    private AccountStatus status;

    @JsonBackReference
    private List<TransactionDto> transactions;

    private LocalDateTime closedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
