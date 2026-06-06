package com.example.springappaccountservice;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.springappaccountservice.model.Account;
import com.example.springappaccountservice.model.AccountRequest;
import com.example.springappaccountservice.model.AccountStatus;
import com.example.springappaccountservice.model.AccountType;
import com.example.springappaccountservice.model.RequestStatus;
import com.example.springappaccountservice.repository.AccountRepository;
import com.example.springappaccountservice.repository.AccountRequestRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountRequestRepository accountRequestRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> DataInitializer: Starting Account Service data initialization...");

        // Initialize Accounts
        if (accountRepository.count() == 0) {
            System.out.println(">>> Initializing Accounts...");
            
            List<Account> accounts = Arrays.asList(
                    createAccount("1001001001", AccountType.SAVINGS, new BigDecimal("50000.00"), 1L),
                    createAccount("1001001002", AccountType.CHECKING, new BigDecimal("25000.00"), 2L),
                    createAccount("1001001003", AccountType.CURRENT, new BigDecimal("100000.00"), 3L),
                    createAccount("1001001004", AccountType.SAVINGS, new BigDecimal("75000.00"), 4L),
                    createAccount("1001001005", AccountType.INVESTMENT, new BigDecimal("150000.00"), 5L),
                    createAccount("1001001006", AccountType.CREDIT, new BigDecimal("30000.00"), 6L),
                    createAccount("1001001007", AccountType.CHECKING, new BigDecimal("45000.00"), 7L),
                    createAccount("1001001008", AccountType.SAVINGS, new BigDecimal("120000.00"), 8L),
                    createAccount("1001001009", AccountType.CURRENT, new BigDecimal("200000.00"), 1L),
                    createAccount("1001001010", AccountType.INVESTMENT, new BigDecimal("250000.00"), 2L));

            for (Account account : accounts) {
                accountRepository.save(account);
                System.out.println("  - Created account: " + account.getAccountNumber() + " for user: " + account.getUserId());
            }
        }

        // Initialize Account Requests
        if (accountRequestRepository.count() == 0) {
            System.out.println(">>> Initializing Account Requests...");
            
            List<AccountRequest> requests = Arrays.asList(
                    createAccountRequest(3L, AccountType.CREDIT, new BigDecimal("50000.00"),
                            "Need credit account for business expenses", RequestStatus.APPROVED),
                    createAccountRequest(4L, AccountType.INVESTMENT, new BigDecimal("100000.00"),
                            "Want to start investment account", RequestStatus.PENDING),
                    createAccountRequest(5L, AccountType.CURRENT, new BigDecimal("500000.00"),
                            "Business account for company operations", RequestStatus.APPROVED),
                    createAccountRequest(6L, AccountType.SAVINGS, new BigDecimal("25000.00"),
                            "Additional savings account", RequestStatus.REJECTED),
                    createAccountRequest(7L, AccountType.CHECKING, new BigDecimal("10000.00"),
                            "Second checking account for daily use", RequestStatus.PENDING),
                    createAccountRequest(8L, AccountType.INVESTMENT, new BigDecimal("75000.00"),
                            "Investment portfolio account", RequestStatus.APPROVED));

            for (AccountRequest request : requests) {
                accountRequestRepository.save(request);
                String status = request.getStatus().toString();
                System.out.println("  - Created account request for user: " + request.getUserId() + " with status: " + status);
            }
        }

        System.out.println(">>> DataInitializer: Account Service data initialization completed!\n");
    }

    private Account createAccount(String accountNumber, AccountType accountType, BigDecimal balance, Long userId) {
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setAccountType(accountType);
        account.setBalance(balance);
        account.setUserId(userId);
        account.setStatus(AccountStatus.ACTIVE);
        account.setPinGenerated(false);
        return account;
    }

    private AccountRequest createAccountRequest(Long userId, AccountType accountType, BigDecimal initialDeposit,
            String purpose, RequestStatus status) {
        AccountRequest request = new AccountRequest();
        request.setUserId(userId);
        request.setAccountType(accountType);
        request.setInitialDeposit(initialDeposit);
        request.setAccountPurpose(purpose);
        request.setStatus(status);
        
        if (status == RequestStatus.APPROVED) {
            request.setReviewedBy(1L); // admin
            request.setReviewNotes("Approved - Account created successfully");
        } else if (status == RequestStatus.REJECTED) {
            request.setReviewedBy(2L); // finance manager
            request.setReviewNotes("Rejected - Does not meet criteria");
        }
        
        return request;
    }
}
