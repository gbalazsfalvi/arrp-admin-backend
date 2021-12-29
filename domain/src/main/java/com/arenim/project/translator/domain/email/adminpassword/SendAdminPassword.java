package com.arenim.project.translator.domain.email.adminpassword;

import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.MailMessageParams;

public interface SendAdminPassword {
	void sendAdminPassword(Credentials credentials);

	interface Credentials {
		MailMessageParams getMailMessageParams();

		static Credentials getInstance(String recipients, String username, String password, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, username, password, language, colorTheme);
		}
	}
}
