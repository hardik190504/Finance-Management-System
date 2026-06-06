package com.example.springapppaymentservice;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.springapppaymentservice.model.Payment;
import com.example.springapppaymentservice.model.PaymentMethod;
import com.example.springapppaymentservice.model.PaymentStatus;
import com.example.springapppaymentservice.repository.PaymentRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> DataInitializer: Starting Payment Service data initialization...");

        // Initialize Payments
        if (paymentRepository.count() == 0) {
            System.out.println(">>> Initializing Payments...");
            
            List<Payment> payments = Arrays.asList(
                    createPayment("PAY001", 1L, 1L, new BigDecimal("5000.00"), PaymentMethod.CREDIT_CARD,
                            PaymentStatus.COMPLETED, "TXN001", LocalDateTime.now().minusDays(5)),
                    createPayment("PAY002", 1L, 2L, new BigDecimal("3500.00"), PaymentMethod.DEBIT_CARD,
                            PaymentStatus.COMPLETED, "TXN002", LocalDateTime.now().minusDays(4)),
                    createPayment("PAY003", 2L, 3L, new BigDecimal("7500.00"), PaymentMethod.BANK_TRANSFER,
                            PaymentStatus.COMPLETED, "TXN003", LocalDateTime.now().minusDays(3)),
                    createPayment("PAY004", 3L, 4L, new BigDecimal("2000.00"), PaymentMethod.UPI,
                            PaymentStatus.PENDING, null, null),
                    createPayment("PAY005", 4L, 5L, new BigDecimal("10000.00"), PaymentMethod.WALLET,
                            PaymentStatus.PROCESSING, null, null),
                    createPayment("PAY006", 5L, 6L, new BigDecimal("4500.00"), PaymentMethod.CREDIT_CARD,
                            PaymentStatus.COMPLETED, "TXN006", LocalDateTime.now().minusDays(2)),
                    createPayment("PAY007", 2L, 7L, new BigDecimal("6000.00"), PaymentMethod.BANK_TRANSFER,
                            PaymentStatus.COMPLETED, "TXN007", LocalDateTime.now().minusDays(1)),
                    createPayment("PAY008", 3L, 8L, new BigDecimal("8500.00"), PaymentMethod.DEBIT_CARD,
                            PaymentStatus.PENDING, null, null),
                    createPayment("PAY009", 4L, 1L, new BigDecimal("3000.00"), PaymentMethod.UPI,
                            PaymentStatus.COMPLETED, "TXN009", LocalDateTime.now()),
                    createPayment("PAY010", 5L, 2L, new BigDecimal("12000.00"), PaymentMethod.CREDIT_CARD,
                            PaymentStatus.FAILED, null, null));

            for (Payment payment : payments) {
                paymentRepository.save(payment);
                System.out.println("  - Created payment: " + payment.getPaymentNumber() + " with status: " + payment.getPaymentStatus());
            }
        }

        System.out.println(">>> DataInitializer: Payment Service data initialization completed!\n");
    }

    private Payment createPayment(String paymentNumber, Long accountId, Long userId, BigDecimal amount,
            PaymentMethod paymentMethod, PaymentStatus paymentStatus, String transactionReference,
            LocalDateTime paymentDate) {
        Payment payment = new Payment();
        payment.setPaymentNumber(paymentNumber);
        payment.setAccountId(accountId);
        payment.setUserId(userId);
        payment.setAmount(amount);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus(paymentStatus);
        payment.setTransactionReference(transactionReference);
        payment.setPaymentDate(paymentDate);
        return payment;
    }
}
