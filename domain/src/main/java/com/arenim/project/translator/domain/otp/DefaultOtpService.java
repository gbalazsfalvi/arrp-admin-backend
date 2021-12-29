package com.arenim.project.translator.domain.otp;


import com.arenim.project.translator.domain.otp.hmac.HmacGenerator;
import com.arenim.project.translator.domain.otp.hmac.OtpCounter;
import com.arenim.project.translator.domain.otp.hmac.OtpSpec;
import com.arenim.project.translator.domain.otp.hmac.OtpToken;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Optional;

public class DefaultOtpService implements OtpService {
    private static final Integer MAX_COUNTER = Integer.MAX_VALUE;
    private static final int OTP_KEY_LENGTH = 8;
    private static final String OTP_KEY_ALPHABET = "BCDFGHJKMPQRTVWXY2346789";

    private SecureRandom random;
    private OtpConfigParameter otpConfigParameter;

    public DefaultOtpService(OtpConfigParameter otpConfigParameter) {
        this.otpConfigParameter = otpConfigParameter;
        this.random = new SecureRandom();
    }

    @Override
    public BigInteger generateOtp(String otpKey, long counter) {
        try {
            byte[] key = Base64.getDecoder().decode(otpKey);
            String otp = HmacGenerator.generateOTP(otpConfigParameter.getAlgorithm(), key, counter, "", otpConfigParameter.getLength(), false, 0);
            return new BigInteger(otp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String generateOtpKey() {
        try {
            StringBuilder otpKeyCandidate = new StringBuilder();
            for (int i = 0; i < OTP_KEY_LENGTH; i++) {
                int position = random.nextInt(OTP_KEY_ALPHABET.length());
                otpKeyCandidate.append(OTP_KEY_ALPHABET.charAt(position));
            }
            return Base64.getEncoder().encodeToString(otpKeyCandidate.toString().getBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer generateCounter() {
        return random.nextInt(MAX_COUNTER);
    }

    @Override
    public Optional<OtpCounter> verify(OtpToken token, OtpSpec otpSpec) {
        while (otpSpec.hasNext()) {
            OtpToken next = otpSpec.next();
            if (token.getValue().equals(next.getValue())) {
                return Optional.of(otpSpec.getOtpCounter());
            }
        }
        return Optional.empty();
    }
}