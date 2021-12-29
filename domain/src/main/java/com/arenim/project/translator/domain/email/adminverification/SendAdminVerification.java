package com.arenim.project.translator.domain.email.adminverification;

import com.arenim.project.translator.domain.email.MailLanguage;
import com.arenim.project.translator.domain.email.MailMessageParams;

public interface SendAdminVerification {
	void sendAdminVerification(Credentials credentials);

	interface Credentials {
		MailMessageParams getMailMessageParams();

		static Credentials getInstance(String recipients, String otp, MailLanguage language, String colorTheme) {
			return new CredentialsImpl(recipients, otp, language, colorTheme);
		}
	}
}
