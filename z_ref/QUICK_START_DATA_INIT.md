# Quick Start: Data Initialization Scripts

## ✅ What Has Been Created

I've created automatic data initialization scripts for all 4 microservices. Each service will now populate dummy data when it starts!

---

## 📁 Files Created

### 1. DataInitializer Classes (4 files)
- ✅ `springappuserservice/src/main/java/com/example/springappuserservice/DataInitializer.java`
- ✅ `springappaccountservice/src/main/java/com/example/springappaccountservice/DataInitializer.java`
- ✅ `springapppaymentservice/src/main/java/com/example/springapppaymentservice/DataInitializer.java`
- ✅ `springapptransactionservice/src/main/java/com/example/springapptransactionservice/DataInitializer.java`

### 2. Documentation Files (4 files)
- ✅ `DATA_INITIALIZATION_GUIDE.md` - Comprehensive guide to data initialization
- ✅ `DUMMY_DATA_REFERENCE.md` - Complete reference of all dummy data
- ✅ `DATA_INITIALIZER_INTEGRATION_GUIDE.md` - Technical integration details
- ✅ `QUICK_START_DATA_INIT.md` - This file!

### 3. Startup Scripts (2 files)
- ✅ `start-all-services.sh` - For Linux/macOS
- ✅ `start-all-services.bat` - For Windows

---

## 🚀 How to Use

### Option 1: Start All Services at Once (Recommended)

**On Windows:**
```bash
cd c:\Users\lenovo\Desktop\javaBackend-1
start-all-services.bat
```

**On Linux/macOS:**
```bash
cd /path/to/javaBackend-1
chmod +x start-all-services.sh
./start-all-services.sh
```

**What happens:**
- All 5 services start automatically
- Each service initializes its dummy data
- Services are ready for testing in ~30-60 seconds

### Option 2: Start Services Manually

```bash
# Terminal 1 - User Service
cd springappuserservice
mvn clean spring-boot:run

# Terminal 2 - Account Service
cd springappaccountservice
mvn clean spring-boot:run

# Terminal 3 - Payment Service
cd springapppaymentservice
mvn clean spring-boot:run

# Terminal 4 - Transaction Service
cd springapptransactionservice
mvn clean spring-boot:run

# Terminal 5 - API Gateway
cd apigateway
mvn clean spring-boot:run
```

---

## 📊 Data Created Per Service

### User Service (Port 8081)
- **8 Users** (1 Admin, 1 Finance Manager, 6 Account Holders)
- **32 Notifications** (4 per user)
- **6 Chat Messages** (sample support conversations)
- **8 Sessions** (1 per user)

**Sample Credentials:**
```
Username: admin
Password: Admin123
Email: admin@bank.com

Username: john_doe
Password: Password123
Email: john.doe@email.com
```

### Account Service (Port 8082)
- **10 Accounts** (SAVINGS, CHECKING, CURRENT, CREDIT, INVESTMENT)
  - Account numbers: 1001001001 - 1001001010
  - Balances: 25,000 - 250,000
- **6 Account Requests** (with various statuses: APPROVED, PENDING, REJECTED)

### Payment Service (Port 8083)
- **10 Payments**
  - Payment numbers: PAY001 - PAY010
  - Methods: CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER, UPI, WALLET
  - Statuses: COMPLETED, PENDING, PROCESSING, FAILED
  - Amounts: 2,000 - 12,000

### Transaction Service (Port 8084)
- **15 Transactions**
  - Transaction numbers: TRX001 - TRX015
  - Types: DEPOSIT, WITHDRAWAL, TRANSFER, PAYMENT, REFUND
  - Statuses: COMPLETED, PENDING, PROCESSING
  - Complete balance tracking (before/after)

---

## 🔍 Console Output to Expect

When services start, you'll see:

```
>>> DataInitializer: Starting User Service data initialization...
>>> Initializing Users...
  - Created user: admin
  - Created user: finance_mgr
  - Created user: john_doe
  ...
>>> Initializing Notifications...
  - Created notifications for user: admin
  ...
>>> Initializing Chat Messages...
>>> Initializing Sessions...
>>> DataInitializer: User Service data initialization completed!
```

**Similar messages** appear for each service.

---

## ✅ Verification Steps

After all services start:

### 1. Check Console for Success Messages
Look for: `>>> DataInitializer: ... initialization completed!`

### 2. Test with API Calls
```bash
# Get all users
curl http://localhost:8081/api/users

# Get all accounts
curl http://localhost:8082/api/accounts

# Get all payments
curl http://localhost:8083/api/payments

# Get all transactions
curl http://localhost:8084/api/transactions
```

### 3. Check Response
Should return JSON with dummy data. Example:
```json
{
  "id": 1,
  "username": "admin",
  "email": "admin@bank.com",
  "role": "ADMIN",
  "isActive": true
}
```

---

## 📝 Key Features

✅ **Automatic**: Runs when service starts - no manual setup needed
✅ **Idempotent**: Won't create duplicates if data already exists (uses `count() == 0` check)
✅ **Complete**: Includes all 4 microservices
✅ **Realistic**: Sample data includes meaningful relationships and values
✅ **In-Memory**: Data cleared on service restart (fresh start every time)
✅ **Logged**: Console output shows all data being created

---

## 🛠️ Customization

### Add More Users
Edit `springappuserservice/DataInitializer.java`:
```java
List<User> users = Arrays.asList(
    createUser("admin", "admin@bank.com", ...),
    createUser("NEW_USER", "new@email.com", ...)  // Add here
);
```

### Change Initial Balances
Edit `springappaccountservice/DataInitializer.java`:
```java
createAccount("1001001001", AccountType.SAVINGS, new BigDecimal("99999.00"), 1L)
                                                   // Change balance here
```

### Add Transaction Types
Edit `springapptransactionservice/DataInitializer.java` and add new transactions to the list.

### Disable Initialization (if needed)
Change in any DataInitializer:
```java
if (false) {  // Disables initialization
    // ... initialization code
}
```

---

## 🐛 Troubleshooting

### Problem: No data in service after startup
**Solution**: 
1. Check console for `>>> DataInitializer: ... initialization completed!` message
2. Wait 30-60 seconds after seeing "Application started" message
3. Check that repository endpoint is accessible

### Problem: Services won't start
**Solution**:
1. Make sure Maven is installed: `mvn --version`
2. Check that ports 8081-8085 are available
3. Check Java is installed: `java --version`
4. Try: `mvn clean install` before running

### Problem: Data not persisting between restarts
**Expected Behavior!** The app uses in-memory storage, so:
- Data is cleared when service stops
- Data is repopulated when service starts again
- This is intentional for development

### Problem: Duplicate data after restart
**Solution**: 
1. Restart all services completely
2. The `count() == 0` check should prevent duplicates
3. If still happening, check database configuration

---

## 📚 Documentation Files Reference

| File | Purpose | Who Should Read |
|------|---------|-----------------|
| `DATA_INITIALIZATION_GUIDE.md` | Comprehensive overview | Everyone |
| `DUMMY_DATA_REFERENCE.md` | Complete data schema | Developers, Testers |
| `DATA_INITIALIZER_INTEGRATION_GUIDE.md` | Technical details | Developers |
| `QUICK_START_DATA_INIT.md` | Quick reference (this file) | Everyone |

---

## 🎯 Next Steps

1. **Run Services**: Use the startup script or manual terminal commands
2. **Wait for Initialization**: Watch console for completion messages (~30-60s)
3. **Test APIs**: Call endpoints to verify data is present
4. **Start Development**: Use the sample data for testing
5. **Customize if Needed**: Modify DataInitializer files as required

---

## 📊 Data Statistics

| Item | Count |
|------|-------|
| Total Users | 8 |
| Total Accounts | 10 |
| Total Payments | 10 |
| Total Transactions | 15 |
| Total Notifications | 32 |
| Total Chat Messages | 6 |
| Total Sessions | 8 |
| **Total Data Records** | **~83** |

---

## ⚙️ Technical Details

- **Technology**: Spring Boot `CommandLineRunner`
- **Execution**: On startup, after beans are initialized
- **Trigger**: `@Component` annotation + `CommandLineRunner` interface
- **Safety**: Uses `count() == 0` to prevent duplicates
- **Database**: H2 In-Memory (configuration in `application.yml`)
- **Repos**: Auto-injected via `@Autowired`

---

## 📞 Summary

You now have fully functional data initialization that:

✅ Runs automatically when each service starts
✅ Populates realistic dummy data without manual effort
✅ Uses Spring Boot best practices
✅ Prevents duplicate data with intelligent checks
✅ Provides comprehensive logging/output
✅ Can be easily customized
✅ Works perfectly with in-memory database

**No more manually creating test data! Everything is automated.** 🎉

---

**Version**: 1.0
**Created**: 2024
**Status**: ✅ Ready to Use
