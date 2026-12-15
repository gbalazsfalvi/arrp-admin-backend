package hu.balazsfalvi.arrp.admin.domain.email.adminpassword;

import hu.balazsfalvi.arrp.admin.domain.email.MailLanguage;
import hu.balazsfalvi.arrp.admin.domain.email.MailMessageParams;

public interface SendAdminPassword {
	void sendAdminPassword(Credentials credentials);

	interface Credentials {
		MailMessageParams getMailMessageParams();

		static Credentials getInstance(String recipients, String username, String password, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, username, password, language, colorTheme);
		}
	}
}
