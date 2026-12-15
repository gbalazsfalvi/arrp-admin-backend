package hu.balazsfalvi.arrp.admin.domain.otp.hmac;

public interface OtpCounter {
	Integer getValue();
	OtpCounter next();
	boolean hasNext();

	static OtpCounter fromLongWithLimit(Integer value, int limit) {
		return new OtpCounterImpl(value, limit);
	}
}
