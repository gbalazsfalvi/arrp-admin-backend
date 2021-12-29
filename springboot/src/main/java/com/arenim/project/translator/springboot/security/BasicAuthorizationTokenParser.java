package com.arenim.project.translator.springboot.security;

import org.springframework.util.Assert;

import java.util.Base64;

public class BasicAuthorizationTokenParser {
    private static final String DELIMITER = ":";

    private String username;
    private String password;

    public BasicAuthorizationTokenParser(String basicAuthorizationToken) {
        Assert.notNull(basicAuthorizationToken, "Basic Authorization Token can not be null!!!");
        String base64AuthToken = basicAuthorizationToken.split("Basic ")[1];
        byte[] decodedBase64Token = Base64.getDecoder().decode(base64AuthToken);
        String plainTextAuthToken = new String(decodedBase64Token);
        Assert.isTrue(plainTextAuthToken.contains(":"), "Cannot parse basic authorization token");
        String[] credentials = plainTextAuthToken.split(DELIMITER);
        this.username = credentials[0];
        this.password = credentials[1];
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
