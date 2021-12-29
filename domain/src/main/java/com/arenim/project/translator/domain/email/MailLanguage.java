package com.arenim.project.translator.domain.email;

public enum MailLanguage {
    HU,
    EN;

    public String value() {
        return name();
    }

    public static MailLanguage fromValue(String v) {
        return valueOf(v);
    }
}
