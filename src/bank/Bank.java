/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bank;

import java.util.*;

/**
 *
 * @author Zainab
 */
public class Bank {
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, Account> accounts = new HashMap<>();

    public User addUser(String id, String name, String email) {
        User c = new User(id, name, email);
        users.put(id, c);
        return c;
    }

    public Account openAccount(String accountId, String userId, double initialBalance) {
        if (!users.containsKey(userId))
            throw new IllegalArgumentException("User not found");
        Account acc = new Account(accountId, initialBalance);
        accounts.put(accountId, acc);
        return acc;
    }

    public Account getAccount(String id) {
        return accounts.get(id);
    }
}
