package com.arenim.project.translator.domain.email.banadmin;


import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.MailMessageParams;
import com.arenim.project.translator.domain.email.MailTemplate;

import java.util.HashMap;
import java.util.Map;

class CredentialsImpl implements BanAdminNotification.Credentials {
	private String recipients;
	private String username;
	private MailLanguage language;
	private String colorTheme;
	private boolean banned;

	CredentialsImpl(String recipients, String username, boolean banned, MailLanguage language, String colorTheme) {
		this.recipients = recipients;
		this.username = username;
		this.banned = banned;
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
			MailTemplate.BAN_ADMIN_NOTIFICATION,
			this.toMap());
	}

	private Map<String, Object> toMap() {
		Map<String, Object> map = new HashMap<>();
		map.put("username", username);
		map.put("banned", banned);
		return map;
	}

}
