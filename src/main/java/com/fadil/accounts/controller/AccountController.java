package com.fadil.accounts.controller;

import com.fadil.accounts.entity.Account;
import com.fadil.accounts.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public void create(@RequestBody Account account){
        accountService.create(account);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Account> search(){
        return accountService.search();
    }

}
