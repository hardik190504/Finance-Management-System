package com.example.springapptransactionservice;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.springapptransactionservice.model.Transaction;
import com.example.springapptransactionservice.model.TransactionStatus;
import com.example.springapptransactionservice.model.TransactionType;
import com.example.springapptransactionservice.repository.TransactionRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> DataInitializer: Starting Transaction Service data initialization...");

        // Initialize Transactions
        if (transactionRepository.count() == 0) {
            System.out.println(">>> Initializing Transactions...");
            
            List<Transaction> transactions = Arrays.asList(
                    createTransaction("TRX001", 1L, 1L, TransactionType.DEPOSIT, new BigDecimal("25000.00"),
                            "Initial deposit", new BigDecimal("0.00"), new BigDecimal("25000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(30)),
                    createTransaction("TRX002", 1L, 1L, TransactionType.WITHDRAWAL, new BigDecimal("5000.00"),
                            "Cash withdrawal", new BigDecimal("25000.00"), new BigDecimal("20000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(20)),
                    createTransaction("TRX003", 1L, 1L, TransactionType.TRANSFER, new BigDecimal("10000.00"),
                            "Transfer to account 1001001002", new BigDecimal("20000.00"), new BigDecimal("10000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(15)),
                    createTransaction("TRX004", 2L, 2L, TransactionType.DEPOSIT, new BigDecimal("15000.00"),
                            "Salary deposit", new BigDecimal("0.00"), new BigDecimal("15000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(10)),
                    createTransaction("TRX005", 2L, 2L, TransactionType.PAYMENT, new BigDecimal("3500.00"),
                            "Bill payment - Electricity", new BigDecimal("15000.00"), new BigDecimal("11500.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(8)),
                    createTransaction("TRX006", 3L, 3L, TransactionType.DEPOSIT, new BigDecimal("50000.00"),
                            "Business deposit", new BigDecimal("0.00"), new BigDecimal("50000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(25)),
                    createTransaction("TRX007", 3L, 3L, TransactionType.TRANSFER, new BigDecimal("20000.00"),
                            "Transfer to vendor account", new BigDecimal("50000.00"), new BigDecimal("30000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(12)),
                    createTransaction("TRX008", 4L, 4L, TransactionType.REFUND, new BigDecimal("2500.00"),
                            "Refund from previous purchase", new BigDecimal("0.00"), new BigDecimal("2500.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(5)),
                    createTransaction("TRX009", 5L, 5L, TransactionType.DEPOSIT, new BigDecimal("75000.00"),
                            "Investment fund deposit", new BigDecimal("0.00"), new BigDecimal("75000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(20)),
                    createTransaction("TRX010", 5L, 5L, TransactionType.WITHDRAWAL, new BigDecimal("10000.00"),
                            "Partial withdrawal", new BigDecimal("75000.00"), new BigDecimal("65000.00"),
                            TransactionStatus.PENDING, LocalDateTime.now().minusHours(2)),
                    createTransaction("TRX011", 1L, 1L, TransactionType.PAYMENT, new BigDecimal("2000.00"),
                            "Online shopping payment", new BigDecimal("10000.00"), new BigDecimal("8000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(3)),
                    createTransaction("TRX012", 2L, 2L, TransactionType.TRANSFER, new BigDecimal("5000.00"),
                            "Transfer to friend", new BigDecimal("11500.00"), new BigDecimal("6500.00"),
                            TransactionStatus.PROCESSING, LocalDateTime.now().minusHours(1)),
                    createTransaction("TRX013", 6L, 6L, TransactionType.DEPOSIT, new BigDecimal("30000.00"),
                            "Initial credit limit", new BigDecimal("0.00"), new BigDecimal("30000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(15)),
                    createTransaction("TRX014", 7L, 7L, TransactionType.DEPOSIT, new BigDecimal("20000.00"),
                            "Monthly deposit", new BigDecimal("0.00"), new BigDecimal("20000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(7)),
                    createTransaction("TRX015", 8L, 8L, TransactionType.DEPOSIT, new BigDecimal("60000.00"),
                            "Large deposit", new BigDecimal("0.00"), new BigDecimal("60000.00"),
                            TransactionStatus.COMPLETED, LocalDateTime.now().minusDays(18)));

            for (Transaction transaction : transactions) {
                transactionRepository.save(transaction);
                System.out.println("  - Created transaction: " + transaction.getTransactionNumber() + " (" + transaction.getTransactionType() + ") with status: " + transaction.getStatus());
            }
        }

        System.out.println(">>> DataInitializer: Transaction Service data initialization completed!\n");
    }

    private Transaction createTransaction(String transactionNumber, Long accountId, Long userId,
            TransactionType transactionType, BigDecimal amount, String description, BigDecimal balanceBefore,
            BigDecimal balanceAfter, TransactionStatus status, LocalDateTime createdAt) {
        Transaction transaction = new Transaction();
        transaction.setTransactionNumber(transactionNumber);
        transaction.setAccountId(accountId);
        transaction.setUserId(userId);
        transaction.setTransactionType(transactionType);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setBalanceBefore(balanceBefore);
        transaction.setBalanceAfter(balanceAfter);
        transaction.setStatus(status);
        transaction.setCreatedAt(createdAt);
        return transaction;
    }
}
