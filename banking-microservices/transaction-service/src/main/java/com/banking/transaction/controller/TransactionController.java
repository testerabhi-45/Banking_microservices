package com.banking.transaction.controller;

import com.banking.transaction.model.Transaction;
import com.banking.transaction.repository.TransactionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    // 1. Fund Transfer (Logs the record transaction history)
    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transferFunds(
            @RequestParam String fromAccount,
            @RequestParam String toAccount,
            @RequestParam double amount) {

        Transaction tx = new Transaction();
        tx.setSourceAccountNumber(fromAccount);
        tx.setDestinationAccountNumber(toAccount);
        tx.setAmount(amount);
        tx.setStatus("SUCCESS"); // In a full logic block, this would evaluate the account balance API
        tx.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(repository.save(tx));
    }

    // 2. View Transaction History
    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<Transaction>> getHistory(@PathVariable String accountNumber) {
        List<Transaction> history = repository.findBySourceAccountNumberOrDestinationAccountNumber(accountNumber, accountNumber);
        return ResponseEntity.ok(history);
    }
}