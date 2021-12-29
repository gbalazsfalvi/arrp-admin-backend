package com.arenim.project.translator.domain.email.content;

import com.arenim.project.translator.domain.email.MailSenderService;

public interface TemplateProcessor {
    MailContent process(MailSenderService.MailParameters mailParameters);
}
