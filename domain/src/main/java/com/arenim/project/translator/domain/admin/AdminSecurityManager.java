package com.arenim.project.translator.domain.admin;

public interface AdminSecurityManager {
    String hashPassword(String plaintext);
    boolean checkBCrypt(String candidatePassword, String storedPassword);
}
