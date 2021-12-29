package com.arenim.project.translator.domain.email;

import java.util.Map;

public interface MailSenderService {
    void sendEmail(MailParameters mailParameters);

    interface MailParameters {
        String getRecipient();

        String getBcc();

        String getCc();

        String getLanguage();

		String getColorTheme();

        String getTemplate();

        Map<String, Object> getParameters();
    }
}
