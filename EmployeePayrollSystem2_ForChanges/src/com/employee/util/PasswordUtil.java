package com.employee.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Very lightweight password hashing using SHA-256, purely with java.security
 * (no external security framework, as required by the project constraints).
 * NOTE: for a real production system you would use a salted, slow hash
 * (bcrypt/argon2) — SHA-256 is used here only to keep the project dependency-free.
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(rawPassword.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException | java.io.UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to hash password", e);
        }
    }

    public static boolean matches(String rawPassword, String storedHash) {
        return hash(rawPassword).equals(storedHash);
    }
}
