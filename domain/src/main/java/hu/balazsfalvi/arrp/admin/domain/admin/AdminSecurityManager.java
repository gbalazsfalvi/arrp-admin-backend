package hu.balazsfalvi.arrp.admin.domain.admin;

public interface AdminSecurityManager {
    String hashPassword(String plaintext);
    boolean checkBCrypt(String candidatePassword, String storedPassword);
}
