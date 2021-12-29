package com.arenim.project.translator.domain.email;

import org.springframework.util.Assert;

import java.util.Map;

public class MailMessageParams implements MailSenderService.MailParameters {

	private String recipient;
	private String bcc;
	private String cc;
	private MailLanguage language;
	private String colorTheme;
	private Map<String, Object> parameters;
	private MailTemplate mailTemplate;

	public MailMessageParams(String recipient, String cc, String bcc, MailLanguage language, String colorTheme, MailTemplate mailTemplate, Map<String, Object> parameters) {
		Assert.notNull(mailTemplate, "MailTemplate can not be null!");
		Assert.notNull(language, "Language can not be null!");
		Assert.notNull(recipient, "Recipient can not be null!");
		this.recipient = recipient;
		this.cc = cc;
		this.bcc = bcc;
		this.language = language;
		this.colorTheme = colorTheme;
		this.mailTemplate = mailTemplate;
		this.parameters = parameters;
	}

	@Override
	public String getRecipient() {
		return recipient;
	}

	@Override
	public String getBcc() {
		return bcc;
	}

	@Override
	public String getCc() {
		return cc;
	}

	@Override
	public String getLanguage() {
		return language.value();
	}

	@Override
	public String getColorTheme() {
		return colorTheme;
	}

	@Override
	public String getTemplate() {
		return mailTemplate.value();
	}

	@Override
	public Map<String, Object> getParameters() {
		return parameters;
	}
}
