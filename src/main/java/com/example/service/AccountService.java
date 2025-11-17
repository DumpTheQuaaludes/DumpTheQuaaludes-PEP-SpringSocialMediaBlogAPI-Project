package com.example.service;

import com.example.entity.Account;
import com.example.exception.DuplicateUsernameException;
import com.example.exception.UnauthorizedAccessException;
import com.example.repository.AccountRepository;
import com.example.exception.DuplicateUsernameException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import javax.transaction.Transactional;

@Service
@Transactional
public class AccountService {
    AccountRepository accountRepository;

    @Autowired
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /*
     * This method will retrieve all accounts from the Account database table
     * 
     * @return All of the accounts
     * 
     * public List<Account> getAllAccounts() {
     * return accountRepository.findAll();
     * }
     */

    /*
     * This method will check and see if a username appears in the
     */
    public boolean doesUsernameExist(Account account) {
        return accountRepository.findByUsername(account.getUsername()) != null;
    }

    public boolean checkInput(Account account) {
        // validate password
        if (account.getPassword() == null || account.getPassword().length() < 4) {
            return true;
        }

        // validate username
        if (account.getUsername() == null || account.getUsername().trim().isEmpty()) {
            return true;
        }

        return false;
    }

    /*
     * This will register a user to the database
     * 
     * @return account without ID
     * 
     * @return null if account already exists
     */
    public Account registerUser(Account account) {

        if (checkInput(account)) {
            return null;
        }

        if (doesUsernameExist(account)) {
            throw new DuplicateUsernameException(account.getUsername());
        }

        return accountRepository.save(account);
    }

    public Account loginUser(Account account) {
        if (checkInput(account)) {
            throw new UnauthorizedAccessException();
        }

        Account currentAccount = accountRepository.findByUsername(account.getUsername());
        if (currentAccount == null) {
            throw new UnauthorizedAccessException();
        }

        if (!currentAccount.getPassword().equals(account.getPassword())) {
            throw new UnauthorizedAccessException();
        }

        return currentAccount;
    }
}
