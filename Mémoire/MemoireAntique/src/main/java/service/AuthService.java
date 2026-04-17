package service;

import dao.UserDAO;
import java.sql.Timestamp;
import model.User;
import util.PasswordUtil;
import util.ValidationUtil;

public class AuthService {
    private static final int MAX_ATTEMPTS = 5;
    private static final long LOCK_MINUTES = 15L;
    private final UserDAO userDAO = new UserDAO();

    public User login(String email, String password) throws Exception {
        if (!ValidationUtil.isValidEmail(email) || !ValidationUtil.isNotEmpty(password)) {
            throw new Exception("Enter a valid email and password.");
        }
        User user = userDAO.getUserByEmail(email.trim().toLowerCase());
        if (user == null) {
            throw new Exception("No account found with that email.");
        }
        if (!user.isActive()) {
            throw new Exception("Your account has been deactivated.");
        }
        Timestamp now = new Timestamp(System.currentTimeMillis());
        if (user.getLockedUntil() != null && user.getLockedUntil().after(now)) {
            throw new Exception("Account locked. Try again after 15 minutes.");
        }
        if (!PasswordUtil.verify(password, user.getPassword())) {
            int attempts = user.getFailedAttempts() + 1;
            userDAO.incrementFailedAttempts(user.getUserId());
            if (attempts >= MAX_ATTEMPTS) {
                Timestamp until = new Timestamp(System.currentTimeMillis() + LOCK_MINUTES * 60L * 1000L);
                userDAO.lockAccount(user.getUserId(), until);
                throw new Exception("Account locked for 15 minutes after too many attempts.");
            }
            throw new Exception("Incorrect password. " + (MAX_ATTEMPTS - attempts) + " attempts left.");
        }
        userDAO.resetFailedAttempts(user.getUserId());
        return userDAO.getUserById(user.getUserId());
    }

    public void register(String fullName, String email, String phone, String password, String confirm) throws Exception {
        if (!ValidationUtil.isValidName(fullName)) {
            throw new Exception("Full name must contain only letters and spaces.");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            throw new Exception("Enter a valid email address.");
        }
        if (!ValidationUtil.isValidPhone(phone)) {
            throw new Exception("Phone must be 10 digits.");
        }
        if (!ValidationUtil.isValidPassword(password)) {
            throw new Exception("Password must include 8 characters, uppercase, number, and special character.");
        }
        if (!password.equals(confirm)) {
            throw new Exception("Password confirmation does not match.");
        }
        if (userDAO.getUserByEmail(email.trim().toLowerCase()) != null) {
            throw new Exception("Email is already registered.");
        }
        if (userDAO.getUserByPhone(phone) != null) {
            throw new Exception("Phone number is already registered.");
        }
        User user = new User();
        user.setFullName(fullName.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setPhone(phone.trim());
        user.setPassword(PasswordUtil.hash(password));
        user.setRole("customer");
        userDAO.insertUser(user);
    }

    public void changePassword(int userId, String oldPassword, String newPassword, String confirm) throws Exception {
        User user = userDAO.getUserById(userId);
        if (user == null || !PasswordUtil.verify(oldPassword, user.getPassword())) {
            throw new Exception("Old password is incorrect.");
        }
        if (!ValidationUtil.isValidPassword(newPassword)) {
            throw new Exception("New password must include uppercase, number, and special character.");
        }
        if (!newPassword.equals(confirm)) {
            throw new Exception("New password confirmation does not match.");
        }
        userDAO.updatePassword(userId, PasswordUtil.hash(newPassword));
    }
}
