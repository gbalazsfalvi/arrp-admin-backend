package com.arenim.project.translator.domain.otp.hmac;

import java.math.BigInteger;

public interface OtpToken {
    BigInteger getValue();

    static OtpToken from(BigInteger value) {
        return () -> value;
    }
}
