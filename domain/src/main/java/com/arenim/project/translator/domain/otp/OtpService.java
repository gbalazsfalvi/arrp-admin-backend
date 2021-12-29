package com.arenim.project.translator.domain.otp;

import com.arenim.project.translator.domain.otp.hmac.OtpCounter;
import com.arenim.project.translator.domain.otp.hmac.OtpSpec;
import com.arenim.project.translator.domain.otp.hmac.OtpToken;

import java.math.BigInteger;
import java.util.Optional;

public interface OtpService {
    BigInteger generateOtp(String secret, long counter);

    String generateOtpKey();

    Integer generateCounter();

    Optional<OtpCounter> verify(OtpToken token, OtpSpec otpSpec);
}
