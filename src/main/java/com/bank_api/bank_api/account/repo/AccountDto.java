package com.bank_api.bank_api.account.repo;

import com.bank_api.bank_api.account.entity.Account;
import com.bank_api.bank_api.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountDto extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByUserId  (Long userId);
}
