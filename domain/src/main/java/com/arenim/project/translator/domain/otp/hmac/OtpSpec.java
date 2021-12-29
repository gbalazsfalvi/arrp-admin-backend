package com.arenim.project.translator.domain.otp.hmac;

public interface OtpSpec {
	OtpCounter getOtpCounter();
	OtpToken next();
	boolean hasNext();
}