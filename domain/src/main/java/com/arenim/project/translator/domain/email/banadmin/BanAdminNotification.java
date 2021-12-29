package com.arenim.project.translator.domain.email.banadmin;


import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.MailMessageParams;

public interface BanAdminNotification {
	void sendBanAdminNotification(Credentials credentials);

	interface Credentials {
		static Credentials getInstance(String recipients, String username, boolean banned, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, username, banned, language, colorTheme);
		}

		MailMessageParams getMailMessageParams();
	}
}
