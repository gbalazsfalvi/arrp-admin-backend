package hu.balazsfalvi.arrp.admin.springboot.security;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

public class UsernamePasswordAuthentication extends UsernamePasswordAuthenticationToken {
    private String username;
    private String password;

    public UsernamePasswordAuthentication(String username, String password) {
        super(username, password);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
