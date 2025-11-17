package com.example.service;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import com.example.exception.ClientErrorException;
import com.example.exception.DuplicateUsernameException;
import com.example.exception.UnauthorizedAccessException;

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
     * This method will check and see if a username appears in the database
     * 
     * @return true if the username exists in the database
     */
    public boolean doesUsernameExist(Account account) {
        return accountRepository.findByUsername(account.getUsername()) != null;
    }

    /*
     * this method will check if the username and password are valid inputs
     * 
     * @returns true if account and password are valid
     */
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

    //
    // QUESTION 1
    //
    public Account registerUser(Account account) {

        if (checkInput(account)) {
            throw new ClientErrorException(); // throw 400
        }

        if (doesUsernameExist(account)) {
            throw new DuplicateUsernameException(account.getUsername()); // throw 409
        }

        return accountRepository.save(account);
    }

    //
    // QUESTION 2
    //
    public Account loginUser(Account account) {
        if (checkInput(account)) {
            throw new UnauthorizedAccessException(); // throw 401
        }

        Account currentAccount = accountRepository.findByUsername(account.getUsername());
        if (currentAccount == null) {
            throw new UnauthorizedAccessException(); // throw 401
        }

        if (!currentAccount.getPassword().equals(account.getPassword())) {
            throw new UnauthorizedAccessException(); // throw 401
        }

        return currentAccount;
    }
}
