package com.employee.service;

import com.employee.dao.UserDAO;
import com.employee.model.User;
import com.employee.util.Constants;
import com.employee.util.PasswordUtil;
import com.employee.file.LogUtil;

import java.time.LocalDateTime;


public class LoginService {

    private final UserDAO userDAO = new UserDAO();
    private int failedAttempts = 0;

    
    public User login(String username, String password) {
        if (isLockedOut()) {
            LogUtil.warn("Login blocked - max attempts exceeded for username: " + username);
            return null;
        }

        User user = userDAO.findByUsername(username);
        if (user != null && PasswordUtil.matches(password, user.getPasswordHash())) {
            failedAttempts = 0;
            userDAO.updateLastLogin(user.getUserId(), LocalDateTime.now());
            LogUtil.info("Successful login for username: " + username);
            return user;
        }

        failedAttempts++;
        LogUtil.warn("Failed login attempt #" + failedAttempts + " for username: " + username);
        return null;
    }

    public boolean isLockedOut() {
        return failedAttempts >= Constants.MAX_LOGIN_ATTEMPTS;
    }

    public int getRemainingAttempts() {
        return Math.max(0, Constants.MAX_LOGIN_ATTEMPTS - failedAttempts);
    }

    public void resetAttempts() {
        failedAttempts = 0;
    }

    public void logout(User user) {
        LogUtil.info("User logged out: " + (user != null ? user.getUsername() : "unknown"));
    }
}
