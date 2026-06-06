# Dummy Data Reference - Complete Schema

## Summary of Initialized Data

This document provides a complete reference of all dummy data automatically initialized when services start.

---

## User Service Data

### Users (8 Total)

| ID | Username | Email | Role | Status | Phone |
|----|----------|-------|------|--------|-------|
| 1 | admin | admin@bank.com | ADMIN | Active | 919XXXXXXXXX |
| 2 | finance_mgr | finance@bank.com | FINANCE_MANAGER | Active | 919XXXXXXXXX |
| 3 | john_doe | john.doe@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |
| 4 | jane_smith | jane.smith@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |
| 5 | bob_wilson | bob.wilson@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |
| 6 | alice_brown | alice.brown@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |
| 7 | charlie_davis | charlie.davis@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |
| 8 | diana_miller | diana.miller@email.com | ACCOUNT_HOLDER | Active | 919XXXXXXXXX |

**Password for all ACCOUNT_HOLDERS**: `Password123`
**Password for ADMIN**: `Admin123`
**Password for FINANCE_MANAGER**: `FinMgr123`

### Notifications (32 Total - 4 per user)

Each user receives:
1. Welcome notification (INFO)
2. Account Created notification (SUCCESS)
3. Security Alert notification (WARNING)
4. Transaction Confirmed notification (SUCCESS)

**Sample Notification IDs**: 1-32
**Default State**: All unread (isRead = false)

### Chat Messages (6 Total)

| ID | From | To | Type | Message | Session | Status |
|----|------|----|----|---------|---------|--------|
| 1 | User 3 | Admin (1) | Question | "Hello, I need help with my account" | chat-session-1 | Unread |
| 2 | Admin (1) | User 3 | Response | "Hello! How can I assist you today?" | chat-session-1 | Unread |
| 3 | User 3 | Admin (1) | Question | "I want to increase my account limit" | chat-session-1 | Unread |
| 4 | Admin (1) | User 3 | Response | "Sure, let me check your account details." | chat-session-1 | Unread |
| 5 | User 4 | Admin (1) | Question | "What are the transaction fees?" | chat-session-2 | Unread |
| 6 | Admin (1) | User 4 | Response | "Our transaction fees are competitive..." | chat-session-2 | Unread |

### Sessions (8 Total - 1 per user)

Each user has one active session:
- Session ID: `session-{userId}-{timestamp}`
- Token: `jwt-token-{userId}-sample`
- Device: Chrome on Windows
- Status: Active
- Expiration: 24 hours from creation

---

## Account Service Data

### Accounts (10 Total)

| Account ID | Account Number | Type | Balance | User ID | Status | PIN Generated |
|-----------|----------------|------|---------|---------|--------|-----------------|
| 1 | 1001001001 | SAVINGS | 50,000.00 | 1 | ACTIVE | false |
| 2 | 1001001002 | CHECKING | 25,000.00 | 2 | ACTIVE | false |
| 3 | 1001001003 | CURRENT | 100,000.00 | 3 | ACTIVE | false |
| 4 | 1001001004 | SAVINGS | 75,000.00 | 4 | ACTIVE | false |
| 5 | 1001001005 | INVESTMENT | 150,000.00 | 5 | ACTIVE | false |
| 6 | 1001001006 | CREDIT | 30,000.00 | 6 | ACTIVE | false |
| 7 | 1001001007 | CHECKING | 45,000.00 | 7 | ACTIVE | false |
| 8 | 1001001008 | SAVINGS | 120,000.00 | 8 | ACTIVE | false |
| 9 | 1001001009 | CURRENT | 200,000.00 | 1 | ACTIVE | false |
| 10 | 1001001010 | INVESTMENT | 250,000.00 | 2 | ACTIVE | false |

### Account Requests (6 Total)

| Request ID | User ID | Account Type | Initial Deposit | Status | Reviewed By | Notes |
|-----------|---------|--------------|-----------------|--------|-------------|-------|
| 1 | 3 | CREDIT | 50,000.00 | APPROVED | Admin (1) | Approved - Account created |
| 2 | 4 | INVESTMENT | 100,000.00 | PENDING | - | Under Review |
| 3 | 5 | CURRENT | 500,000.00 | APPROVED | Admin (1) | Approved - Account created |
| 4 | 6 | SAVINGS | 25,000.00 | REJECTED | Finance Mgr (2) | Rejected - Criteria not met |
| 5 | 7 | CHECKING | 10,000.00 | PENDING | - | Under Review |
| 6 | 8 | INVESTMENT | 75,000.00 | APPROVED | Admin (1) | Approved - Account created |

---

## Payment Service Data

### Payments (10 Total)

| Payment ID | Payment # | Account | User | Amount | Method | Status | Transaction Ref | Date |
|-----------|-----------|---------|------|--------|--------|--------|-----------------|------|
| 1 | PAY001 | 1 | 1 | 5,000.00 | CREDIT_CARD | COMPLETED | TXN001 | 5 days ago |
| 2 | PAY002 | 1 | 2 | 3,500.00 | DEBIT_CARD | COMPLETED | TXN002 | 4 days ago |
| 3 | PAY003 | 2 | 3 | 7,500.00 | BANK_TRANSFER | COMPLETED | TXN003 | 3 days ago |
| 4 | PAY004 | 3 | 4 | 2,000.00 | UPI | PENDING | - | Today |
| 5 | PAY005 | 4 | 5 | 10,000.00 | WALLET | PROCESSING | - | Today |
| 6 | PAY006 | 5 | 6 | 4,500.00 | CREDIT_CARD | COMPLETED | TXN006 | 2 days ago |
| 7 | PAY007 | 2 | 7 | 6,000.00 | BANK_TRANSFER | COMPLETED | TXN007 | 1 day ago |
| 8 | PAY008 | 3 | 8 | 8,500.00 | DEBIT_CARD | PENDING | - | Today |
| 9 | PAY009 | 4 | 1 | 3,000.00 | UPI | COMPLETED | TXN009 | Today |
| 10 | PAY010 | 5 | 2 | 12,000.00 | CREDIT_CARD | FAILED | - | Today |

**Payment Status Distribution**:
- COMPLETED: 6 payments
- PENDING: 2 payments
- PROCESSING: 1 payment
- FAILED: 1 payment

---

## Transaction Service Data

### Transactions (15 Total)

| Txn ID | Txn # | Account | User | Type | Amount | Status | Balance Before | Balance After | Description | Date |
|--------|-------|---------|------|------|--------|--------|-----------------|---------------|-------------|------|
| 1 | TRX001 | 1 | 1 | DEPOSIT | 25,000.00 | COMPLETED | 0.00 | 25,000.00 | Initial deposit | 30 days ago |
| 2 | TRX002 | 1 | 1 | WITHDRAWAL | 5,000.00 | COMPLETED | 25,000.00 | 20,000.00 | Cash withdrawal | 20 days ago |
| 3 | TRX003 | 1 | 1 | TRANSFER | 10,000.00 | COMPLETED | 20,000.00 | 10,000.00 | Transfer to 1001001002 | 15 days ago |
| 4 | TRX004 | 2 | 2 | DEPOSIT | 15,000.00 | COMPLETED | 0.00 | 15,000.00 | Salary deposit | 10 days ago |
| 5 | TRX005 | 2 | 2 | PAYMENT | 3,500.00 | COMPLETED | 15,000.00 | 11,500.00 | Bill payment - Electricity | 8 days ago |
| 6 | TRX006 | 3 | 3 | DEPOSIT | 50,000.00 | COMPLETED | 0.00 | 50,000.00 | Business deposit | 25 days ago |
| 7 | TRX007 | 3 | 3 | TRANSFER | 20,000.00 | COMPLETED | 50,000.00 | 30,000.00 | Transfer to vendor | 12 days ago |
| 8 | TRX008 | 4 | 4 | REFUND | 2,500.00 | COMPLETED | 0.00 | 2,500.00 | Refund from purchase | 5 days ago |
| 9 | TRX009 | 5 | 5 | DEPOSIT | 75,000.00 | COMPLETED | 0.00 | 75,000.00 | Investment fund deposit | 20 days ago |
| 10 | TRX010 | 5 | 5 | WITHDRAWAL | 10,000.00 | PENDING | 75,000.00 | 65,000.00 | Partial withdrawal | 2 hours ago |
| 11 | TRX011 | 1 | 1 | PAYMENT | 2,000.00 | COMPLETED | 10,000.00 | 8,000.00 | Online shopping | 3 days ago |
| 12 | TRX012 | 2 | 2 | TRANSFER | 5,000.00 | PROCESSING | 11,500.00 | 6,500.00 | Transfer to friend | 1 hour ago |
| 13 | TRX013 | 6 | 6 | DEPOSIT | 30,000.00 | COMPLETED | 0.00 | 30,000.00 | Initial credit limit | 15 days ago |
| 14 | TRX014 | 7 | 7 | DEPOSIT | 20,000.00 | COMPLETED | 0.00 | 20,000.00 | Monthly deposit | 7 days ago |
| 15 | TRX015 | 8 | 8 | DEPOSIT | 60,000.00 | COMPLETED | 0.00 | 60,000.00 | Large deposit | 18 days ago |

**Transaction Status Distribution**:
- COMPLETED: 12 transactions (80%)
- PENDING: 1 transaction (6.7%)
- PROCESSING: 1 transaction (6.7%)

**Transaction Type Distribution**:
- DEPOSIT: 6 transactions (40%)
- WITHDRAWAL: 2 transactions (13.3%)
- TRANSFER: 3 transactions (20%)
- PAYMENT: 2 transactions (13.3%)
- REFUND: 1 transaction (6.7%)

---

## Data Relationships & Dependencies

### User → Accounts
- User 1: Accounts 1, 9
- User 2: Accounts 2, 10
- User 3: Account 3
- User 4: Account 4
- User 5: Account 5
- User 6: Account 6
- User 7: Account 7
- User 8: Account 8

### Account → Transactions
- Account 1: Transactions 1, 2, 3, 11
- Account 2: Transactions 4, 5, 12
- Account 3: Transactions 6, 7
- Account 4: Transaction 8
- Account 5: Transactions 9, 10
- Account 6: Transaction 13
- Account 7: Transaction 14
- Account 8: Transaction 15

### Account → Payments
- Account 1: Payments 1, 9
- Account 2: Payments 7
- Account 3: Payments 3, 8
- Account 4: Payments 4
- Account 5: Payments 2, 5, 6, 10

---

## Query Examples

### Find all completed transactions for Account 1
```
Amount: 5,000 + 10,000 + 2,000 = 17,000 in withdrawals/transfers/payments
```

### Find all pending payments
```
Payment IDs: 4, 5, 8 (3 payments)
Total Amount: 2,000 + 10,000 + 8,500 = 20,500
```

### Find all account requests for a specific user
```
User 5: Request ID 3 (APPROVED, CURRENT, 500,000.00)
User 6: Request ID 4 (REJECTED, SAVINGS, 25,000.00)
```

---

## Data Validation Notes

1. **All balances are positive** (>= 0)
2. **Transaction balance integrity**: balanceAfter = balanceBefore ± amount
3. **User IDs match** across all services (1-8)
4. **Account numbers are unique** (1001001001-1001001010)
5. **Payment numbers are unique** (PAY001-PAY010)
6. **Transaction numbers are unique** (TRX001-TRX015)
7. **Notification count** matches expected (4 per user)
8. **Session count** equals user count (8)

---

## Statistics

| Metric | Value |
|--------|-------|
| Total Users | 8 |
| Total Accounts | 10 |
| Total Payments | 10 |
| Total Transactions | 15 |
| Total Notifications | 32 |
| Total Chat Messages | 6 |
| Total Sessions | 8 |
| **Total Data Records** | **~83** |

---

## Notes for Testing

1. Use User ID 1 (admin) for administrative operations
2. Use User ID 2 (finance_mgr) for financial reviews
3. Use Users 3-8 for customer/account holder operations
4. Test completed transactions with TRX001-TRX009, TRX011, TRX013-TRX015
5. Test pending transactions with TRX010
6. Test processing transactions with TRX012

---

**Data Generation Date**: On service startup
**Data Type**: In-memory (H2 Database)
**Persistence**: None (cleared on service restart)
**Next Regeneration**: Next service startup
