package com.fadil.accounts.service;

import com.fadil.accounts.entity.Account;
import com.fadil.accounts.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public void create(Account account){
        this.accountRepository.save(account);
    }

    public List<Account> search() {

        return this.accountRepository.findAll();
    }
}
