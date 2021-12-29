package com.arenim.project.translator.springboot.mail;

import com.arenim.project.translator.domain.email.content.MailContent;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

class HtmlMailContent implements MailContent {
    private String html;
    private String subject;

    HtmlMailContent(String htmlString) {
        Document document = Jsoup.parse(htmlString);
        this.subject = document.head().select("title").text();
        this.html = htmlString;
    }

    public String getHtml() {
        return this.html;
    }

    public String getSubject() {
        return this.subject;
    }
}
