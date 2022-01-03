package com.arenim.project.translator.springboot.security;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class SessionCookie {
    private static final String ORIGIN_HEADER = "Origin";
    private static final String REFERER_HEADER = "Referer";

    private static final String NAME = "ADMIN-SESSION-ID";
    private static final SessionCookie NONE = new SessionCookie(null);

    private String sessionId;

    public SessionCookie(String sessionId) {
        this.sessionId = sessionId;
    }

    public static SessionCookie from(HttpServletRequest request) {
        if (request.getCookies() == null) {
            return NONE;
        }
        Optional<Cookie> sessionCookie = Arrays.stream(request.getCookies())
                .filter(c -> NAME.equals(c.getName()))
                .findFirst();
        return sessionCookie.map(cookie -> new SessionCookie(cookie.getValue())).orElse(NONE);
    }

    public void setCookie(HttpServletResponse response, HttpServletRequest request) {
        String domainName = getOrigin(request);
        boolean localhost = "203.0.113.10".equals(domainName);
        String value = NAME + "=" + sessionId;
        String domain = "Domain=" + domainName;//FROM config
        String path = "Path=/service";
        String secure = localhost ? null : "Secure";
        String httpOnly = "HttpOnly";
        String sameSite = "SameSite=Strict";
        String cookieExpires = "Max-Age=" + 600;
        String cookieValue = Arrays.stream(new String[]{
                value,
                domain,
                path,
                secure,
                httpOnly,
                sameSite,
                cookieExpires
        }).filter(Objects::nonNull)
                .collect(Collectors.joining("; "));
        response.setHeader("Set-Cookie", cookieValue);
    }

    private String getOrigin(HttpServletRequest request) {
        String origin = Optional.ofNullable(request.getHeader(ORIGIN_HEADER))
                .orElse(request.getHeader(REFERER_HEADER));
        return getHost(origin);
    }

    private String getHost(String origin) {
        try {
            URL url = new URL(origin);
            return url.getHost();
        } catch (MalformedURLException e) {
            throw new RuntimeException("Bad origin format");
        }
    }

    public Optional<String> getSessionId() {
        return Optional.ofNullable(sessionId);
    }

}
