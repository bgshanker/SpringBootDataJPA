package com.bgs.atm.service;

import com.bgs.atm.entity.Account;
import com.bgs.atm.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AtmService {

    private final AccountRepository accountRepository;

    public AtmService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Account withdraw(String accNo, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accNo).orElseThrow(() -> new RuntimeException("Account not found"));
        if (account.getBalance() != null && account.getBalance().compareTo(amount) < 0) {
           throw new RuntimeException("Not enough funds to withdraw");
        }
        account.setBalance(account.getBalance().subtract(amount));
        return accountRepository.save(account);
    }

    @Transactional
    public Account deposit(String accNo, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accNo).orElseThrow(() -> new RuntimeException("Account not found"));
        if (amount.compareTo(BigDecimal.valueOf(0)) < 0) {
            throw new RuntimeException("Wrong amount to deposit");
        }
        account.setBalance(account.getBalance().add(amount));
        return accountRepository.save(account);
    }

    @Transactional
    public BigDecimal getBalance(String accNo) {
        Account account = accountRepository.findByAccountNumber(accNo).orElseThrow(() -> new RuntimeException("Account not found"));
        return account.getBalance();
    }
}
