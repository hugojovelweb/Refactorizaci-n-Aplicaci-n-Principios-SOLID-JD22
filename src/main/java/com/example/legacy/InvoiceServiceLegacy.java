package com.example.legacy;

import java.util.ArrayList;
import java.util.List;

public class InvoiceServiceLegacy {

    private List<InvoiceItem> items = new ArrayList<>();
    private String customerEmail;

    public void addItem(String name, int qty, double price) {
        items.add(new InvoiceItem(name, qty, price));
    }

    public void setCustomerEmail(String email) {
        this.customerEmail = email;
    }

    public double calculateTotal(String taxType) {
        double subtotal = items.stream().mapToDouble(i -> i.price * i.qty).sum();
        double tax = 0;
        if ("IVA".equals(taxType)) {
            tax = subtotal * 0.13;
        } else if ("ISR".equals(taxType)) {
            tax = subtotal * 0.25;
        }
        return subtotal + tax;
    }

    public void saveToDatabase() {
        MySQLRepository repo = new MySQLRepository();
        repo.saveInvoice(items, customerEmail);
    }

    public byte[] generatePdf() {
        StringBuilder sb = new StringBuilder();
        sb.append("Factura para: ").append(customerEmail).append("\n");
        for (InvoiceItem it : items) {
            sb.append(it.name).append(" x").append(it.qty).append(" = ").append(it.price * it.qty).append("\n");
        }
        return sb.toString().getBytes();
    }

    public void notifyCustomer() {
        NotifierFat notifier = new EmailAndSmsNotifier();
        notifier.sendEmail(customerEmail, "Su factura está lista");
    }

    static class InvoiceItem {
        String name; int qty; double price;
        InvoiceItem(String name, int qty, double price) {
            this.name = name; this.qty = qty; this.price = price;
        }
    }

    static class MySQLRepository {
        void saveInvoice(List<InvoiceItem> items, String email) {
            System.out.println("Guardado en MySQL para " + email + " (" + items.size() + " items)");
        }
    }

    interface NotifierFat {
        void sendEmail(String to, String message);
        void sendSms(String phone, String message);
        void sendPush(String deviceId, String message);
    }

    static class EmailAndSmsNotifier implements NotifierFat {
        @Override public void sendEmail(String to, String message) { System.out.println("Email a " + to + ": " + message); }
        @Override public void sendSms(String phone, String message) {}
        @Override public void sendPush(String deviceId, String message) {}
    }
}
