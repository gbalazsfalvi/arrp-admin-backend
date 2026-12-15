package hu.balazsfalvi.arrp.admin.domain.otp.hmac;

public interface OtpSpec {
	OtpCounter getOtpCounter();
	OtpToken next();
	boolean hasNext();
}