package hu.balazsfalvi.arrp.admin.springboot.security.authenticationprovider;

import hu.balazsfalvi.arrp.admin.domain.adminsession.AdminSessionDO;
import hu.balazsfalvi.arrp.admin.domain.adminsession.AdminSessionDao;
import hu.balazsfalvi.arrp.admin.domain.adminsession.ValidateOtpToken;
import hu.balazsfalvi.arrp.admin.domain.otp.AdminHotpAuthorizationToken;
import hu.balazsfalvi.arrp.admin.domain.otp.hmac.OtpToken;
import hu.balazsfalvi.arrp.admin.springboot.security.HotpAuthenticationToken;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;

import java.io.IOException;
import java.util.Collections;


public class HotpAuthenticationProvider implements AuthenticationProvider {

    private AdminSessionDao adminSessionDao;
    private ValidateOtpToken validateOtpToken;

    public HotpAuthenticationProvider(AdminSessionDao adminSessionDao, ValidateOtpToken validateOtpToken) {
        this.adminSessionDao = adminSessionDao;
        this.validateOtpToken = validateOtpToken;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        var token = (HotpAuthenticationToken) authentication;
        var otpToken = token.getCredentials().getHotpToken().getValue();
        var sessionId = token.getCredentials().getSessionId().getValue();

        OtpToken from = OtpToken.from(otpToken);
        AdminHotpAuthorizationToken adminHotpAuthorizationToken = AdminHotpAuthorizationToken.getInstance(sessionId, otpToken);
		AdminSessionDO adminSession = null;
		try {
			adminSession = validateOtpToken.validateOtp(adminHotpAuthorizationToken);
		} catch (IOException e) {
			e.printStackTrace();
		}
		adminSessionDao.update(adminSession);
		assert adminSession != null;
		return getToken(adminSession);
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return aClass.equals(HotpAuthenticationToken.class);
    }

    private Authentication getToken(AdminSessionDO adminSessionDO) {
        var authenticationToken = new PreAuthenticatedAuthenticationToken(
                adminSessionDO.getAdminId(),
                adminSessionDO.getSessionId(),
                Collections.singletonList(new SimpleGrantedAuthority("PRE_AUTH_USER"))
        );
        authenticationToken.setDetails(adminSessionDO);
        return authenticationToken;
    }
}
