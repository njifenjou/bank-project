package com.bank_api.bank_api.transaction.dtos;

import com.bank_api.bank_api.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionRequest {
    private TransactionType transactionType;
    private BigDecimal amount;
    private String description;
    private String destinationAccountNumber;
}
