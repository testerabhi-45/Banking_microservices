package com.banking.account.controller;

import com.banking.account.model.BankAccount;
import com.banking.account.repository.BankAccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final BankAccountRepository repository;

    public AccountController(BankAccountRepository repository) {
        this.repository = repository;
    }

    // 1. Create Bank Account
    @PostMapping("/create")
    public ResponseEntity<BankAccount> createAccount(@RequestParam String username) {
        BankAccount account = new BankAccount();
        account.setUsername(username);
        account.setAccountNumber("ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        account.setBalance(0.0); // Starts with empty balance
        return ResponseEntity.ok(repository.save(account));
    }

    // 2. Balance Inquiry
    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<Double> getBalance(@PathVariable String accountNumber) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
        return ResponseEntity.ok(account.getBalance());
    }

    // 3. Deposit Money
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<BankAccount> deposit(@PathVariable String accountNumber, @RequestParam double amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
        account.setBalance(account.getBalance() + amount);
        return ResponseEntity.ok(repository.save(account));
    }

    // 4. Withdraw Money
    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<BankAccount> withdraw(@PathVariable String accountNumber, @RequestParam double amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds!");
        }
        account.setBalance(account.getBalance() - amount);
        return ResponseEntity.ok(repository.save(account));
    }

    // 5. Search Customer Account
    @GetMapping("/search")
    public ResponseEntity<BankAccount> searchByUsername(@RequestParam String username) {
        BankAccount account = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("No account found for this user!"));
        return ResponseEntity.ok(account);
    }
}