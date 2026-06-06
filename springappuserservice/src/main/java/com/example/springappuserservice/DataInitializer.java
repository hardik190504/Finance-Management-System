package com.example.springappuserservice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.springappuserservice.model.ChatMessage;
import com.example.springappuserservice.model.Notification;
import com.example.springappuserservice.model.NotificationType;
import com.example.springappuserservice.model.Role;
import com.example.springappuserservice.model.Session;
import com.example.springappuserservice.model.User;
import com.example.springappuserservice.repository.ChatRepository;
import com.example.springappuserservice.repository.NotificationRepository;
import com.example.springappuserservice.repository.SessionRepository;
import com.example.springappuserservice.repository.UserRepository;
import com.example.springappuserservice.service.UserService;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> DataInitializer: Starting User Service data initialization...");

        // Initialize Users
        if (userRepository.count() == 0) {
            System.out.println(">>> Initializing Users...");
            List<User> users = Arrays.asList(
                    createUser("admin", "admin@bank.com", "Admin123", "Admin", "User", Role.ADMIN),
                    createUser("finance_mgr", "finance@bank.com", "FinMgr123", "John", "Manager", Role.FINANCE_MANAGER),
                    createUser("john_doe", "john.doe@email.com", "Password123", "John", "Doe", Role.ACCOUNT_HOLDER),
                    createUser("jane_smith", "jane.smith@email.com", "Password123", "Jane", "Smith", Role.ACCOUNT_HOLDER),
                    createUser("bob_wilson", "bob.wilson@email.com", "Password123", "Bob", "Wilson", Role.ACCOUNT_HOLDER),
                    createUser("alice_brown", "alice.brown@email.com", "Password123", "Alice", "Brown", Role.ACCOUNT_HOLDER),
                    createUser("charlie_davis", "charlie.davis@email.com", "Password123", "Charlie", "Davis", Role.ACCOUNT_HOLDER),
                    createUser("diana_miller", "diana.miller@email.com", "Password123", "Diana", "Miller", Role.ACCOUNT_HOLDER));

            for (User user : users) {
                user.setPhone(generatePhoneNumber());
                user.setDateOfBirth(generateDateOfBirth());
                user.setAddress(generateAddress());
                userRepository.save(user);
                System.out.println("  - Created user: " + user.getUsername());
            }
        }

        // Initialize Notifications
        if (notificationRepository.count() == 0) {
            System.out.println(">>> Initializing Notifications...");
            List<User> allUsers = userRepository.findAll();
            
            for (User user : allUsers) {
                List<Notification> notifications = Arrays.asList(
                        createNotification(user.getId(), "Welcome", "Welcome to Digital Banking Platform",
                                NotificationType.WELCOME, null, "/dashboard"),
                        createNotification(user.getId(), "Account Created", "Your account has been successfully created",
                                NotificationType.ACCOUNT_CREATED, user.getId(), "/accounts"),
                        createNotification(user.getId(), "Security Alert", "New login detected from a new device",
                                NotificationType.WARNING, null, "/settings"),
                        createNotification(user.getId(), "Transaction Confirmed", "Your recent transaction has been confirmed",
                                NotificationType.TRANSACTION, user.getId(), "/transactions"));

                for (Notification notification : notifications) {
                    notificationRepository.save(notification);
                }
                System.out.println("  - Created notifications for user: " + user.getUsername());
            }
        }

        // Initialize Chat Messages
        if (chatRepository.count() == 0) {
            System.out.println(">>> Initializing Chat Messages...");
            List<User> allUsers = userRepository.findAll();
            
            if (allUsers.size() >= 2) {
                User user1 = allUsers.get(0);
                User user2 = allUsers.get(1);
                User admin = allUsers.stream()
                        .filter(u -> u.getRole() == Role.ADMIN)
                        .findFirst()
                        .orElse(user1);

                List<ChatMessage> messages = Arrays.asList(
                        createChatMessage(user1.getId(), Role.ACCOUNT_HOLDER, admin.getId(), Role.ADMIN,
                                "Hello, I need help with my account", "chat-session-1"),
                        createChatMessage(admin.getId(), Role.ADMIN, user1.getId(), Role.ACCOUNT_HOLDER,
                                "Hello! How can I assist you today?", "chat-session-1"),
                        createChatMessage(user1.getId(), Role.ACCOUNT_HOLDER, admin.getId(), Role.ADMIN,
                                "I want to increase my account limit", "chat-session-1"),
                        createChatMessage(admin.getId(), Role.ADMIN, user1.getId(), Role.ACCOUNT_HOLDER,
                                "Sure, let me check your account details.", "chat-session-1"),
                        createChatMessage(user2.getId(), Role.ACCOUNT_HOLDER, admin.getId(), Role.ADMIN,
                                "What are the transaction fees?", "chat-session-2"),
                        createChatMessage(admin.getId(), Role.ADMIN, user2.getId(), Role.ACCOUNT_HOLDER,
                                "Our transaction fees are competitive. Let me send you the details.", "chat-session-2"));

                for (ChatMessage message : messages) {
                    chatRepository.save(message);
                }
                System.out.println("  - Created chat messages");
            }
        }

        // Initialize Sessions
        if (sessionRepository.count() == 0) {
            System.out.println(">>> Initializing Sessions...");
            List<User> allUsers = userRepository.findAll();
            
            for (User user : allUsers) {
                Session session = new Session();
                session.setSessionId("session-" + user.getId() + "-" + System.currentTimeMillis());
                session.setUserId(user.getId());
                session.setToken("jwt-token-" + user.getId() + "-sample");
                session.setDeviceInfo("Chrome on Windows");
                session.setIpAddress(generateRandomIP());
                session.setIsActive(true);
                session.setExpiresAt(LocalDateTime.now().plusHours(24));
                
                sessionRepository.save(session);
                System.out.println("  - Created session for user: " + user.getUsername());
            }
        }

        System.out.println(">>> DataInitializer: User Service data initialization completed!\n");
    }

    private User createUser(String username, String email, String password, String firstName, String lastName,
            Role role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(userService.hashPassword(password)); // Hash password using SHA-256
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setRole(role);
        user.setIsActive(true);
        return user;
    }

    private Notification createNotification(Long userId, String title, String message, NotificationType type,
            Long relatedId, String actionUrl) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setRelatedId(relatedId);
        notification.setActionUrl(actionUrl);
        notification.setIsRead(false);
        return notification;
    }

    private ChatMessage createChatMessage(Long senderId, Role senderRole, Long receiverId, Role receiverRole,
            String message, String chatSessionId) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setSenderId(senderId);
        chatMessage.setSenderRole(senderRole);
        chatMessage.setReceiverId(receiverId);
        chatMessage.setReceiverRole(receiverRole);
        chatMessage.setMessage(message);
        chatMessage.setChatSessionId(chatSessionId);
        chatMessage.setIsRead(false);
        return chatMessage;
    }

    private String generatePhoneNumber() {
        return "91" + (7000000000L + (long) (Math.random() * 9999999999L));
    }

    private LocalDate generateDateOfBirth() {
        return LocalDate.now().minusYears((int) (20 + Math.random() * 40));
    }

    private String generateAddress() {
        String[] streets = { "Main St", "Oak Ave", "Pine Rd", "Elm St", "Maple Dr" };
        String[] cities = { "New York", "Los Angeles", "Chicago", "Houston", "Phoenix" };
        int streetIdx = (int) (Math.random() * streets.length);
        int cityIdx = (int) (Math.random() * cities.length);
        int houseNum = (int) (1 + Math.random() * 999);
        return houseNum + " " + streets[streetIdx] + ", " + cities[cityIdx];
    }

    private String generateRandomIP() {
        return (int) (Math.random() * 256) + "." + (int) (Math.random() * 256) + "."
                + (int) (Math.random() * 256) + "." + (int) (Math.random() * 256);
    }
}
