package com.arenim.project.translator.domain.otp.hmac;

public class OtpCounterImpl implements OtpCounter {
	private Integer value;
	private int limit;

	OtpCounterImpl(Integer value, int limit) {
		this.value = value;
		this.limit = limit;
	}

	@Override
	public Integer getValue() {
		return value;
	}

	@Override
	public OtpCounter next() {
		var next = value == Integer.MAX_VALUE ? 0 : value + 1;
		return OtpCounter.fromLongWithLimit(next, limit - 1);
	}

	@Override
	public boolean hasNext() {
		return limit > 0;
	}
}
