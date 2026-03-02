package com.lab02.lab02;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/account")
public class AccountController {

    private Map<Integer, Account> accounts = new ConcurrentHashMap<>();

    public AccountController() {
        accounts.put(1, new Account(1, 1000.0)); // demo joint account
    }

    @GetMapping("/{id}/balance")
    public double balance(@PathVariable int id) {
        Account acc = accounts.get(id);
        synchronized (acc) {
            return acc.getBalance();
        }
    }

    @PostMapping("/{id}/deposit")
    public double deposit(@PathVariable int id, @RequestParam double amount) {
        Account acc = accounts.get(id);
        synchronized (acc) {
            acc.setBalance(acc.getBalance() + amount);
        }
        return acc.getBalance();
    }

    @PostMapping("/{id}/withdraw")
    public double withdraw(@PathVariable int id, @RequestParam double amount) {
        Account acc = accounts.get(id);
        synchronized (acc) {
            if (acc.getBalance() >= amount) {
                acc.setBalance(acc.getBalance() - amount);
            }
        }
        return acc.getBalance();
    }
}