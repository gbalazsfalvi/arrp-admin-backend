package com.arenim.project.translator.springboot.mail;


import com.arenim.project.translator.domain.email.MailSenderService;
import com.arenim.project.translator.domain.email.content.MailContent;
import com.arenim.project.translator.domain.email.content.TemplateProcessor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailSenderServiceImpl implements MailSenderService {

    private JavaMailSender mailSender;
    private TemplateProcessor templateProcessor;
    private String fromAddress;

    public MailSenderServiceImpl(JavaMailSender mailSender, TemplateProcessor templateProcessor, String fromAddress) {
        this.mailSender = mailSender;
        this.templateProcessor = templateProcessor;
        this.fromAddress = fromAddress;
    }

    @Override
    public void sendEmail( MailSenderService.MailParameters mailParameters) {
        try {
            final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
            final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, "UTF-8");
            message.setFrom(fromAddress);
            MailContent content = templateProcessor.process(mailParameters);
			message.setTo(InternetAddress.parse(mailParameters.getRecipient()));
            message.setSubject(content.getSubject());
            if (mailParameters.getBcc() != null && !mailParameters.getBcc().isEmpty()) {
                message.setBcc(InternetAddress.parse(mailParameters.getBcc()));
            }
            if (mailParameters.getCc() != null && !mailParameters.getCc().isEmpty()) {
                message.setBcc(InternetAddress.parse(mailParameters.getCc()));
            }
            message.setText(content.getHtml(), true);
            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
