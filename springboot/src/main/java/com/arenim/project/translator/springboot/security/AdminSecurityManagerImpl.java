package com.arenim.project.translator.springboot.security;

import com.arenim.project.translator.domain.admin.AdminSecurityManager;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.security.SecureRandom;

public class AdminSecurityManagerImpl implements AdminSecurityManager {
    private SecureRandom random;

    public AdminSecurityManagerImpl(SecureRandom random) {
        this.random = random;
    }

    @Override
    public String hashPassword(String plaintext) {
        String salt = BCrypt.gensalt(10, random);
        return BCrypt.hashpw(plaintext, salt);
    }

    @Override
    public boolean checkBCrypt(String candidatePassword, String storedPassword) {
        try {
            return candidatePassword != null && BCrypt.checkpw(candidatePassword, storedPassword);
        } catch (IllegalArgumentException invalidSalt) {
            return false;
        }
    }
}
