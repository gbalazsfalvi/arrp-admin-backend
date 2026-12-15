package hu.balazsfalvi.arrp.admin.domain.email.adminverification;

import hu.balazsfalvi.arrp.admin.domain.email.MailLanguage;
import hu.balazsfalvi.arrp.admin.domain.email.MailMessageParams;

public interface SendAdminVerification {
	void sendAdminVerification(Credentials credentials);

	interface Credentials {
		MailMessageParams getMailMessageParams();

		static Credentials getInstance(String recipients, String otp, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, otp, language, colorTheme);
		}
	}
}
