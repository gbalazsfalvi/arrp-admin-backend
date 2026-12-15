package hu.balazsfalvi.arrp.admin.domain.email;


import hu.balazsfalvi.arrp.admin.domain.email.adminpassword.SendAdminPassword;
import hu.balazsfalvi.arrp.admin.domain.email.adminverification.SendAdminVerification;
import hu.balazsfalvi.arrp.admin.domain.email.banadmin.BanAdminNotification;

public class TemplateEmailImpl implements SendAdminPassword, SendAdminVerification, BanAdminNotification {

    private MailSenderService mailSenderService;
    private Boolean notifyWhenAdminBanned;

    public TemplateEmailImpl(MailSenderService mailSenderService, boolean notifyWhenAdminBanned) {
        this.mailSenderService = mailSenderService;
        this.notifyWhenAdminBanned = notifyWhenAdminBanned;
    }

    @Override
    public void sendAdminPassword(SendAdminPassword.Credentials credentials) {
        mailSenderService.sendEmail(credentials.getMailMessageParams());
    }



    @Override
    public void sendAdminVerification(SendAdminVerification.Credentials credentials) {
        mailSenderService.sendEmail(credentials.getMailMessageParams());
    }

    @Override
    public void sendBanAdminNotification(BanAdminNotification.Credentials credentials) {
        if (notifyWhenAdminBanned) {
            mailSenderService.sendEmail(credentials.getMailMessageParams());
        }
    }
}
