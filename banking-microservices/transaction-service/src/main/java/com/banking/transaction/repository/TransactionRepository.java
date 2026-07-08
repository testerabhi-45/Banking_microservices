package com.banking.transaction.repository;

import com.banking.transaction.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Fetches history for a specific account numbers
    List<Transaction> findBySourceAccountNumberOrDestinationAccountNumber(String source, String destination);
}