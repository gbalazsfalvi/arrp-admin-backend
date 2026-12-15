package hu.balazsfalvi.arrp.admin.domain.email.adminverification;


import hu.balazsfalvi.arrp.admin.domain.email.CodeFormatter;
import hu.balazsfalvi.arrp.admin.domain.email.MailLanguage;
import hu.balazsfalvi.arrp.admin.domain.email.MailMessageParams;
import hu.balazsfalvi.arrp.admin.domain.email.MailTemplate;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

class CredentialsImpl implements SendAdminVerification.Credentials {
	private String otp;
	private String recipients;
	private MailLanguage language;
	private String colorTheme;

	CredentialsImpl(String recipients, String otpBase64Enc, MailLanguage language, String colorTheme) {
		this.recipients = recipients;
		this.otp = new String(Base64.getDecoder().decode(otpBase64Enc));
		this.language = language;
		this.colorTheme = colorTheme;
	}

	@Override
	public MailMessageParams getMailMessageParams() {
		return new MailMessageParams(recipients,
			null,
			null,
			language,
			colorTheme,
			MailTemplate.ADMIN_VERIFICATION,
			this.toMap());
	}

	private Map<String, Object> toMap() {
		Map<String, Object> map = new HashMap<>();
		map.put("otp", CodeFormatter.adminActivationCode(otp));
		return map;
	}

}
