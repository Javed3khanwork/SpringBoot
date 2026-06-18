package com.jk.bankingapp.service;

import com.jk.bankingapp.dto.AccountDto;
import com.jk.bankingapp.entity.Account;
import org.springframework.stereotype.Service;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);

    void deleteAccountById(Long id);
}
