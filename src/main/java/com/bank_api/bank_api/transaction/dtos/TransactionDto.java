package com.bank_api.bank_api.transaction.dtos;

import com.bank_api.bank_api.account.dtos.AccountDto;
import com.bank_api.bank_api.account.entity.Account;
import com.bank_api.bank_api.enums.TransactionStatus;
import com.bank_api.bank_api.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {

    private Long id;
    private BigDecimal amount;
    private TransactionType transactionType;
    private LocalDate transactionDate;
    private TransactionStatus status;
    @JsonBackReference
    private AccountDto account;
    private String sourceAccount;
    private String destinationAccount;
}
