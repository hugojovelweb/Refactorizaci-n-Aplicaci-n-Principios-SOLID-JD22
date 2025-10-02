package com.example.solid;

public class SimpleEmailNotifier implements EmailNotifier {
    @Override
    public void sendEmail(String to, String message) {
        System.out.println("[EMAIL] to " + to + ": " + message);
    }
}
