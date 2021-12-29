package com.arenim.project.translator.springboot.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.util.Assert;

import java.math.BigInteger;
import java.util.Base64;

public class HotpAuthenticationToken extends AbstractAuthenticationToken {
    private String username;
    private Credentials credentials;

    public HotpAuthenticationToken(SessionId sessionId, String authenticationToken) {
        super(null);
        Assert.notNull(authenticationToken, "Admin authentication token cannot be null");
        String base64Token = new String(Base64.getDecoder().decode(authenticationToken));
        String[] parts = base64Token.split(":");
        BigInteger otp = new BigInteger(parts[1]);
        HotpToken hotpToken = new HotpToken(otp);

        this.username = parts[0];
        this.credentials = new Credentials(hotpToken, sessionId);
    }

    @Override
    public String getPrincipal() {
        return username;
    }

    @Override
    public Credentials getCredentials() {
        return credentials;
    }


    public static class Credentials {
        private HotpToken hotpToken;
        private SessionId sessionId;

        Credentials(HotpToken hotpToken, SessionId sessionId) {
            this.hotpToken = hotpToken;
            this.sessionId = sessionId;
        }

        public HotpToken getHotpToken() {
            return hotpToken;
        }

        public SessionId getSessionId() {
            return sessionId;
        }
    }
}
