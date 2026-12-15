package hu.balazsfalvi.arrp.admin.domain.otp;

import java.math.BigInteger;

public interface AdminHotpAuthorizationToken {
	String getSessionId();
	BigInteger getAuthOtp();

	static AdminHotpAuthorizationToken getInstance(String sessionId, BigInteger authOtp) {
		return new AdminHotpAuthorizationTokenImpl(sessionId, authOtp);
	}
}