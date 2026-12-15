package hu.balazsfalvi.arrp.admin.domain.otp;

import hu.balazsfalvi.arrp.admin.domain.otp.hmac.OtpCounter;
import hu.balazsfalvi.arrp.admin.domain.otp.hmac.OtpSpec;
import hu.balazsfalvi.arrp.admin.domain.otp.hmac.OtpToken;

import java.math.BigInteger;
import java.util.Optional;

public interface OtpService {
    BigInteger generateOtp(String secret, long counter);

    String generateOtpKey();

    Integer generateCounter();

    Optional<OtpCounter> verify(OtpToken token, OtpSpec otpSpec);
}
