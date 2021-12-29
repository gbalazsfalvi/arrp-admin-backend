package com.arenim.project.translator.domain.email;

public enum MailTemplate {

    ADMIN_VERIFICATION,
    ADMIN_PASSWORD,
    BAN_ADMIN_NOTIFICATION;

    public String value() {
        return name();
    }

    public static MailTemplate fromValue(String v) {
        return valueOf(v);
    }
}
