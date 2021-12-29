package com.arenim.project.translator.domain.adminsession;

import com.arenim.project.translator.domain.otp.AdminHotpAuthorizationToken;
import com.arenim.project.translator.domain.otp.OtpConfigParameter;
import com.arenim.project.translator.domain.otp.OtpService;
import com.arenim.project.translator.domain.otp.hmac.OtpCounter;
import com.arenim.project.translator.domain.otp.hmac.OtpSpec;
import com.arenim.project.translator.domain.otp.hmac.OtpSpecImpl;
import com.arenim.project.translator.domain.otp.hmac.OtpToken;


import java.time.LocalDateTime;

public class ValidateOtpToken {

    private OtpService otpService;
    private OtpConfigParameter otpConfigParameter;
    private AdminSessionDao adminSessionDao;

    public ValidateOtpToken(OtpService otpService, OtpConfigParameter otpConfigParameter, AdminSessionDao adminSessionDao) {
        this.otpService = otpService;
        this.otpConfigParameter = otpConfigParameter;
        this.adminSessionDao = adminSessionDao;
    }

    // AdminSessionDO kell hogy legyen
    public AdminSessionDO validateOtp(AdminHotpAuthorizationToken authorizationToken) {
        var adminSession = adminSessionDao.get(authorizationToken.getSessionId()).orElseThrow();
        //adminSession:  {otpKey: "UVFRUVFRUVE=", counter: 4}                  //OtpKey: QQQQQQQQ - Base64 decoded
		adminSession.setOtpKey("UVFRUVFRUVE=");
        String adminSessionOtpKey = adminSession.getOtpKey();
        Integer adminSessionOtpCounter =  adminSession.getOtpCounter();
        OtpSpec spec = new OtpSpecImpl(adminSessionOtpKey, adminSessionOtpCounter, otpConfigParameter.getWindowSize(), otpService);

        // Klient request-bol // 25504492
        OtpToken token = OtpToken.from(authorizationToken.getAuthOtp());

        OtpCounter counter = otpService.verify(token, spec).orElseThrow();
        adminSession.setExpiry(LocalDateTime.now().minusMinutes(10));
        adminSession.setOtpCounter(counter.getValue());
        return adminSession;
    }

}
