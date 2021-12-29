package com.arenim.project.translator.springboot.config;


import com.arenim.project.translator.domain.email.MailSenderService;
import com.arenim.project.translator.domain.email.TemplateEmailImpl;
import com.arenim.project.translator.domain.email.content.TemplateProcessor;
import com.arenim.project.translator.springboot.mail.MailSenderServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
@Import(value = {
        ThymeleafConfig.class
})
public class EmailConfig {

    @Bean
    public TemplateEmailImpl templateEmail(MailSenderService mailSenderService, Environment environment) {
        var notifyWhenAdminBanned = environment.getProperty("license.capabilities.admin.notify-when-banned", Boolean.class, false);
        return new TemplateEmailImpl(mailSenderService, notifyWhenAdminBanned);
    }

    @Bean
    public MailSenderService mailSenderService(JavaMailSender mailSender, TemplateProcessor templateProcessor, Environment env) {
        String from = env.getProperty("admin.mail.from");
        return new MailSenderServiceImpl(mailSender, templateProcessor, from);
    }
}
