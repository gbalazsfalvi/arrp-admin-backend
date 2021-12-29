package com.arenim.project.translator.domain.email.adminpassword;


import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.MailMessageParams;
import com.arenim.project.translator.domain.email.MailTemplate;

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
