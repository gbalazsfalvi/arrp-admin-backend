package com.arenim.project.translator.domain.otp;

import java.security.SecureRandom;

public class RandomSource {

	private static SecureRandom random = new SecureRandom();

	private RandomSource() {
	}

	public static void generateBytes(byte[] bytes) {
		random.nextBytes(bytes);
	}

	public static SecureRandom getRandom() {
		return random;
	}
}
