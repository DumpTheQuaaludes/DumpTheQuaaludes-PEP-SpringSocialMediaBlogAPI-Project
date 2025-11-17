package com.example.service;

import com.example.entity.Account;
import com.example.exception.DuplicateUsernameException;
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
     */
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    /*
     * This method will check and see if a username appears in the
     */
    public boolean doesUsernameExist(Account account) {
        List<Account> all_users = getAllAccounts();

        for (Account user : all_users) {
            if (user.getUsername().equals(account.getUsername())) {
                return true;
            }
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

        // validate password
        if (account.getPassword() == null || account.getPassword().length() < 4) {
            return null;
        }

        // validate username
        if (account.getUsername() == null || account.getUsername().trim().isEmpty()) {
            return null;
        }

        if (doesUsernameExist(account)) {
            throw new DuplicateUsernameException(account.getUsername());
        }

        return accountRepository.save(account);
    }

}
