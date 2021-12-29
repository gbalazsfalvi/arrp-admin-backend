package com.arenim.project.translator.springboot.mail;


import com.arenim.project.translator.domain.email.MailSenderService;
import com.arenim.project.translator.domain.email.content.MailContent;
import com.arenim.project.translator.domain.email.content.TemplateProcessor;
import org.springframework.core.env.Environment;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

public class ThymeleafTemplateProcessor implements TemplateProcessor {
	private TemplateEngine templateEngine;
	private Environment environment;

	public ThymeleafTemplateProcessor(TemplateEngine templateEngine, Environment environment) {
		this.templateEngine = templateEngine;
		this.environment = environment;
	}

	public MailContent process(MailSenderService.MailParameters template) {
		Context context = new Context();
		String color = getThemeColor(template.getColorTheme());
		template.getParameters().put("color", color);
		var translatorUrl = environment.getProperty("translator.url.address", String.class, "https://admin.example.com");
		template.getParameters().put("url", translatorUrl);
		context.setVariables(template.getParameters());
		String htmlTemplateName = template.getTemplate() + "_" + template.getLanguage();
		final String htmlContent = this.templateEngine.process(htmlTemplateName.toLowerCase(), context);
		return new HtmlMailContent(htmlContent);
	}

	private String getThemeColor(String colorTheme) {
		if (colorTheme == null) {
			return "#4f46e5";
		}
		switch (colorTheme) {
			case "blue":
				return "${color}";
			case "green":
				return "#1aa77d";
			case "ocean":
				return "#7bcc7a";
			case "rose":
				return "#d32f2f";
			case "orange":
				return "#f4511e";
			case "yellow":
				return "#ffcc00";
			case "deepOcean":
				return "#009999";
			case "wood":
				return "#663300";
			default:
				return "#4f46e5";
		}
	}
}
