# Test Credentials for Login

## After Updating DataInitializer with Password Hashing

All passwords are now **SHA-256 hashed** when users are created. Use these credentials to login:

---

## Admin Users

### Admin Account
```
Username: admin
Password: Admin123
Email: admin@bank.com
Role: ADMIN
```

### Finance Manager Account
```
Username: finance_mgr
Password: FinMgr123
Email: finance@bank.com
Role: FINANCE_MANAGER
```

---

## Regular Users (Account Holders)

### User 1
```
Username: john_doe
Password: Password123
Email: john.doe@email.com
Role: ACCOUNT_HOLDER
```

### User 2
```
Username: jane_smith
Password: Password123
Email: jane.smith@email.com
Role: ACCOUNT_HOLDER
```

### User 3
```
Username: bob_wilson
Password: Password123
Email: bob.wilson@email.com
Role: ACCOUNT_HOLDER
```

### User 4
```
Username: alice_brown
Password: Password123
Email: alice.brown@email.com
Role: ACCOUNT_HOLDER
```

### User 5
```
Username: charlie_davis
Password: Password123
Email: charlie.davis@email.com
Role: ACCOUNT_HOLDER
```

### User 6
```
Username: diana_miller
Password: Password123
Email: diana.miller@email.com
Role: ACCOUNT_HOLDER
```

---

## How to Login from Frontend

### 1. Use the Login Endpoint
**Endpoint**: `POST /api/auth/login`

**Request Body**:
```json
{
  "username": "admin",
  "password": "Admin123"
}
```

### 2. Get the JWT Token
**Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "user": {
    "id": 1,
    "username": "admin",
    "email": "admin@bank.com",
    "firstName": "Admin",
    "lastName": "User",
    "role": "ADMIN",
    "isActive": true
  }
}
```

### 3. Use Token in Subsequent Requests
**Header**:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## Common Issues & Solutions

### Issue: "Unauthorized" when logging in

**Solution**: 
- Ensure services have been **restarted** after the DataInitializer changes
- Check that password is typed correctly (case-sensitive)
- Verify the username exists in the system

### Issue: Token not working for subsequent requests

**Solution**:
- Make sure token is sent in `Authorization: Bearer {token}` format
- Check that token hasn't expired (24 hours from creation)
- Verify the header format is exactly: `Authorization: Bearer `

### Issue: User exists but password doesn't work

**Solution**:
- This likely means the user was created before password hashing was implemented
- **Fix**: Restart the User Service to reinitialize with hashed passwords

---

## Verification Steps

1. **Start User Service**:
   ```bash
   cd springappuserservice
   mvn clean spring-boot:run
   ```

2. **Watch for console output**:
   ```
   >>> DataInitializer: Starting User Service data initialization...
   >>> Initializing Users...
   - Created user: admin
   - Created user: finance_mgr
   ...
   >>> DataInitializer: User Service data initialization completed!
   ```

3. **Try login with curl**:
   ```bash
   curl -X POST http://localhost:8081/api/auth/login \
     -H "Content-Type: application/json" \
     -d '{
       "username": "admin",
       "password": "Admin123"
     }'
   ```

4. **Expected response** (should have token):
   ```json
   {
     "token": "eyJ...",
     "type": "Bearer",
     "user": {...}
   }
   ```

---

## What Changed

✅ DataInitializer now uses `userService.hashPassword()` to hash passwords
✅ Passwords are SHA-256 hashed when users are created
✅ AuthService properly validates hashed passwords during login
✅ Frontend can now login using the credentials provided above

---

## Important Notes

1. **Password Hashing**: All passwords are hashed with SHA-256 during initialization
2. **Plain Text is NOT Stored**: No plain text passwords are stored in the database
3. **Case Sensitive**: Usernames and passwords are case-sensitive
4. **JWT Token**: Token expires after 24 hours
5. **In-Memory DB**: Data is cleared when service restarts (reinitialize by restarting)

---

**Date**: 2026-05-25
**Version**: 2.0 (Updated with Password Hashing)
