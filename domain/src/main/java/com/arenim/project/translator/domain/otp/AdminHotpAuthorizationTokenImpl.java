package com.arenim.project.translator.domain.otp;

import java.math.BigInteger;

class AdminHotpAuthorizationTokenImpl implements AdminHotpAuthorizationToken {

	private String sessionId;
	private BigInteger authOtp;

	AdminHotpAuthorizationTokenImpl(String sessionId, BigInteger authOtp) {
		this.sessionId = sessionId;
		this.authOtp = authOtp;
	}

	@Override
	public String getSessionId() {
		return sessionId;
	}

	@Override
	public BigInteger getAuthOtp() {
		return authOtp;
	}
}
