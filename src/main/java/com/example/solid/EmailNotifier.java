package com.example.solid;

public interface EmailNotifier {
    void sendEmail(String to, String message);
}

interface SmsNotifier {
    void sendSms(String phone, String message);
}
