package com.arenim.project.translator.domain.otp.hmac;

import com.arenim.project.translator.domain.otp.OtpService;

import java.math.BigInteger;

public class OtpSpecImpl implements OtpSpec {
	private OtpCounter otpCounter;
	private OtpKey otpKey;
	private OtpService otpService;

	public OtpSpecImpl(String key, Integer counter, int limit, OtpService otpService) {

		// OtpService-el fogjuk generalni a HOTP-t counterrel egyutt
		this.otpService = otpService;

		// limit window size 10 - tolerancija
		// Counter 4, db admin session tablabol jon
		otpCounter = OtpCounter.fromLongWithLimit(counter, limit);

		// Request-bol hotp pl: 25504492
		otpKey = OtpKey.fromString(key);
	}

	@Override
	public OtpCounter getOtpCounter() {
		return otpCounter;
	}

	@Override
	public OtpToken next() {
		otpCounter = getOtpCounter().next();
		BigInteger otp = otpService.generateOtp(otpKey.getValue(), otpCounter.getValue());
		return OtpToken.from(otp);
	}

	@Override
	public boolean hasNext() {
		return otpCounter.hasNext();
	}
}
