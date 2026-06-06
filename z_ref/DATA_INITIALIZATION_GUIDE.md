# Data Initialization Guide for Microservices

## Overview
Each microservice in the backend has a `DataInitializer` class that automatically populates dummy data when the service starts. This ensures you always have sample data to work with during development and testing, since the application uses in-memory data storage.

## Files Created

### 1. **User Service DataInitializer**
**Location:** `springappuserservice/src/main/java/com/example/springappuserservice/DataInitializer.java`

**Data Initialized:**
- **Users** (8 total)
  - 1 Admin user
  - 1 Finance Manager
  - 6 Account Holders (customer accounts)
  - Each with complete profile: username, email, password, phone, DOB, address, role

- **Notifications** (4 per user = 32 total)
  - Welcome notification
  - Account created confirmation
  - Security alerts
  - Transaction confirmations

- **Chat Messages** (6 total)
  - Sample conversations between users and admins
  - Organized by chat sessions

- **Sessions** (1 per user = 8 total)
  - Active session tokens for each user
  - IP addresses, device info, expiration times

---

### 2. **Account Service DataInitializer**
**Location:** `springappaccountservice/src/main/java/com/example/springappaccountservice/DataInitializer.java`

**Data Initialized:**
- **Accounts** (10 total)
  - Various account types: SAVINGS, CHECKING, CURRENT, CREDIT, INVESTMENT
  - Account numbers: 1001001001 - 1001001010
  - Realistic balances ranging from 25,000 to 250,000
  - Associated with different users

- **Account Requests** (6 total)
  - 2 APPROVED requests
  - 2 PENDING requests
  - 1 REJECTED request
  - Account creation purposes and initial deposits
  - Review notes and reviewer information

---

### 3. **Payment Service DataInitializer**
**Location:** `springapppaymentservice/src/main/java/com/example/springapppaymentservice/DataInitializer.java`

**Data Initialized:**
- **Payments** (10 total)
  - Payment numbers: PAY001 - PAY010
  - Payment methods: CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER, UPI, WALLET
  - Payment statuses: COMPLETED, PENDING, PROCESSING, FAILED
  - Amounts ranging from 2,000 to 12,000
  - Transaction references for completed payments
  - Payment dates with realistic timestamps

---

### 4. **Transaction Service DataInitializer**
**Location:** `springapptransactionservice/src/main/java/com/example/springapptransactionservice/DataInitializer.java`

**Data Initialized:**
- **Transactions** (15 total)
  - Transaction numbers: TRX001 - TRX015
  - Transaction types: DEPOSIT, WITHDRAWAL, TRANSFER, PAYMENT, REFUND
  - Transaction statuses: COMPLETED, PENDING, PROCESSING
  - Amounts ranging from 2,000 to 75,000
  - Before/after balance tracking
  - Realistic descriptions and timestamps (historical data)

---

## Sample Data Details

### User Credentials
| Username | Email | Password | Role |
|----------|-------|----------|------|
| admin | admin@bank.com | Admin123 | ADMIN |
| finance_mgr | finance@bank.com | FinMgr123 | FINANCE_MANAGER |
| john_doe | john.doe@email.com | Password123 | ACCOUNT_HOLDER |
| jane_smith | jane.smith@email.com | Password123 | ACCOUNT_HOLDER |
| bob_wilson | bob.wilson@email.com | Password123 | ACCOUNT_HOLDER |
| alice_brown | alice.brown@email.com | Password123 | ACCOUNT_HOLDER |
| charlie_davis | charlie.davis@email.com | Password123 | ACCOUNT_HOLDER |
| diana_miller | diana.miller@email.com | Password123 | ACCOUNT_HOLDER |

### Account Types & Distribution
- **SAVINGS**: 3 accounts
- **CHECKING**: 2 accounts
- **CURRENT**: 2 accounts
- **CREDIT**: 1 account
- **INVESTMENT**: 2 accounts

### Transaction Types Distribution
- **DEPOSIT**: 6 transactions
- **WITHDRAWAL**: 2 transactions
- **TRANSFER**: 3 transactions
- **PAYMENT**: 2 transactions
- **REFUND**: 1 transaction
- **PROCESSING**: 1 transaction

---

## How It Works

1. **Automatic Initialization**: When each Spring Boot microservice starts, the `DataInitializer` bean is instantiated.

2. **CommandLineRunner Interface**: The class implements `CommandLineRunner` which executes the `run()` method on startup.

3. **Empty Check**: Before populating data, each initializer checks if the repository is empty (`count() == 0`).
   - If empty: Creates and saves all dummy data
   - If not empty: Skips initialization (useful if data already exists)

4. **Console Output**: During initialization, informative messages are printed to the console:
   ```
   >>> DataInitializer: Starting User Service data initialization...
   >>> Initializing Users...
   - Created user: john_doe
   ...
   >>> DataInitializer: User Service data initialization completed!
   ```

5. **Startup Order**: Services start independently, so each initializer runs when its respective service starts.

---

## When Initialization Occurs

- **On every service startup** if the data has been cleared
- **Only once** per session (subsequent restarts skip if data still exists in memory)
- **Before** the service becomes fully available for requests

---

## Modifying the Dummy Data

To customize the dummy data:

1. Open the respective `DataInitializer.java` file
2. Modify the array values in the `run()` method
3. Adjust quantities by adding/removing items from the `Arrays.asList(...)`
4. Update helper methods to change how data is generated
5. Restart the service

**Example: Adding more users**
```java
createUser("new_user", "new@email.com", "Password123", "New", "User", Role.ACCOUNT_HOLDER),
// Add this line before the closing )
```

---

## Data Relationships

### User Service → Account Service
- Users (User IDs: 1-8) own multiple accounts
- Account requests reference user IDs
- Notifications are linked to users

### Account Service → Payment Service
- Accounts (Account IDs: 1-10) have payments
- Payments reference both account and user IDs

### Transaction Service
- Transactions reference account IDs
- Transactions track before/after balances
- Used to monitor account activity

---

## Important Notes

1. **In-Memory Storage**: All data is stored in memory, so it's lost when services restart.

2. **No Persistence**: Changes made during testing are not saved to disk.

3. **Clean Restart**: After services restart, dummy data is repopulated automatically.

4. **User IDs**: Base user IDs range from 1-8 (matching the 8 created users).

5. **Concurrent Creation**: Each service initializes independently and simultaneously on startup.

6. **Password Security**: In the sample data, passwords are stored as plain text. **In production, passwords must be hashed!**

---

## Sequence of Data Initialization

When starting all services:

```
Time 0s  → User Service starts
Time 1s  → DataInitializer creates 8 users + notifications + chat + sessions
Time 2s  → Account Service starts
Time 3s  → DataInitializer creates 10 accounts + 6 account requests
Time 4s  → Payment Service starts
Time 5s  → DataInitializer creates 10 payments
Time 6s  → Transaction Service starts
Time 7s  → DataInitializer creates 15 transactions
Time 8s  → All services fully initialized and ready for requests
```

---

## Troubleshooting

### Issue: Data not appearing
**Solution**: Check console logs for initialization messages. Look for the ">>> DataInitializer" messages.

### Issue: Some services initialized but others didn't
**Solution**: Check that all services are running. Each initializer is independent.

### Issue: Want to clear and reinitialize data
**Solution**: Restart the service. Since it uses in-memory storage, the data will be cleared automatically.

### Issue: Duplicate data after restart
**Solution**: This shouldn't happen. The `count() == 0` check prevents duplicates.

---

## Future Enhancements

Consider these improvements:

1. **Configuration File**: Move dummy data to `application.yml` for easy customization without code changes
2. **Multiple Profiles**: Different data sets for dev, test, and staging
3. **Seed Data Script**: SQL or JSON files for easy import
4. **Test Data Generator**: Random data generation for stress testing
5. **Relationship Validation**: Ensure all foreign keys are properly linked

---

## Running the Services

To ensure all DataInitializers run:

```bash
# Terminal 1: Start User Service
cd springappuserservice
mvn spring-boot:run

# Terminal 2: Start Account Service
cd springappaccountservice
mvn spring-boot:run

# Terminal 3: Start Payment Service
cd springapppaymentservice
mvn spring-boot:run

# Terminal 4: Start Transaction Service
cd springapptransactionservice
mvn spring-boot:run

# Terminal 5: Start API Gateway
cd apigateway
mvn spring-boot:run
```

All services will automatically populate their dummy data on startup!

---

## Testing the Data

After all services are initialized, you can verify the data through:

1. **REST API Calls**: GET endpoints on each service
2. **Logs**: Check console output for initialization messages
3. **Postman Collections**: Import and test available endpoints
4. **Database Clients**: Connect to in-memory H2 database (if configured)

---

**Last Updated**: 2024
**Version**: 1.0
