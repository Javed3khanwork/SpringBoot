package com.jk.bankingapp.service.impl;

import com.jk.bankingapp.dto.AccountDto;
import com.jk.bankingapp.entity.Account;
import com.jk.bankingapp.mapper.AccountMapper;
import com.jk.bankingapp.repository.AccountRepository;
import com.jk.bankingapp.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccound =  accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccound);
    }

    @Override
    public AccountDto getAccountById(Long id) {
       Account account = accountRepository
               .findById(id)
               .orElseThrow(() -> new RuntimeException("Account Not Found"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public void deleteAccountById(Long id) {
        accountRepository.deleteById(id);
    }


}
