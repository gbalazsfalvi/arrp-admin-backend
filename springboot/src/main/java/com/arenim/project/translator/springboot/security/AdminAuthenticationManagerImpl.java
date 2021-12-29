package com.arenim.project.translator.springboot.security;

import org.apache.commons.codec.binary.Base64;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Formatter;

public class AdminAuthenticationManagerImpl implements AdminAuthenticationManager {
	private static final String CHARS = "23456789abcdefghijkmnpqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ";

	@Override
	public String generateRandomPassword() {
		var random = new SecureRandom();
		var length = random.nextInt(3) + 8;
		var sb = new StringBuilder();
		while (length-- > 0) {
			var index = random.nextInt(CHARS.length());
			sb.append(CHARS, index, index + 1);
		}
		return sb.toString();
	}

	@Override
	public String encodeBase64(String source) {
		return new Base64().encodeToString(source.getBytes());
	}

	@Override
	public String generateSha1Hash(String source) {
		try {
			var md = MessageDigest.getInstance("SHA-1");
			var bytes = md.digest(source.getBytes());
			return toHexString(bytes);
		}
		catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		}
		return null;
	}

	private String toHexString(byte[] bytes) {
		Formatter formatter = new Formatter();
		for (byte b : bytes) {
			formatter.format("%02x", b);
		}
		return formatter.toString();
	}
}
