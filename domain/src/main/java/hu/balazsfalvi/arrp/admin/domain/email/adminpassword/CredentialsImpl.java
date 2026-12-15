package hu.balazsfalvi.arrp.admin.domain.email.adminpassword;


import hu.balazsfalvi.arrp.admin.domain.email.MailLanguage;
import hu.balazsfalvi.arrp.admin.domain.email.MailMessageParams;
import hu.balazsfalvi.arrp.admin.domain.email.MailTemplate;

import java.util.HashMap;
import java.util.Map;

class CredentialsImpl implements SendAdminPassword.Credentials {
	private String recipients;
	private String username;
	private String password;
	private MailLanguage language;
	private String colorTheme;

	CredentialsImpl(String recipients, String username, String password, MailLanguage language, String colorTheme) {
		this.recipients = recipients;
		this.username = username;
		this.password = password;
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
			MailTemplate.ADMIN_PASSWORD,
			this.toMap());
	}

	private Map<String, Object> toMap() {
		Map<String, Object> map = new HashMap<>();
		map.put("username", username);
		map.put("password", password);
		return map;
	}

}
