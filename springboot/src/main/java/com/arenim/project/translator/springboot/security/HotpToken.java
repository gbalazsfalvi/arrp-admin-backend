package com.arenim.project.translator.springboot.security;

import java.math.BigInteger;

public class HotpToken {
	private BigInteger value;

	public HotpToken(BigInteger value) {
		this.value = value;
	}

	public BigInteger getValue() {
		return value;
	}
}