package com.arenim.project.translator.domain.otp.hmac;

public interface OtpKey {
	String getValue();

	static OtpKey fromString(String value) {
		return () -> value;
	}
}
