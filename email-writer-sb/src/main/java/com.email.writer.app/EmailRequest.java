package com.email.writer.app;

import java.util.Map;

public class EmailRequest {
    private String emailContent;
    private String tone; // Added this field

    public String getEmailContent() {
        return emailContent;
    }

    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    // Added this getter method
    public String getTone() {
        return tone;
    }

    // Added this setter method
    public void setTone(String tone) {
        this.tone = tone;
    }
}