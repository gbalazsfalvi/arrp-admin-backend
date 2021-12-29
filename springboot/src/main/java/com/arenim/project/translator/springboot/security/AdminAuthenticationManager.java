package com.arenim.project.translator.springboot.security;

public interface AdminAuthenticationManager {
	String generateRandomPassword();
	String encodeBase64(String source);
	String generateSha1Hash(String source);
}
