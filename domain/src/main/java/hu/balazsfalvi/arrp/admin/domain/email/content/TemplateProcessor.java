package hu.balazsfalvi.arrp.admin.domain.email.content;

import hu.balazsfalvi.arrp.admin.domain.email.MailSenderService;

public interface TemplateProcessor {
    MailContent process(MailSenderService.MailParameters mailParameters);
}
