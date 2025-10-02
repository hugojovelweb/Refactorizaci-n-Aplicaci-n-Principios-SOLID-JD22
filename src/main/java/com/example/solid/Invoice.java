package com.example.solid;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private final String customerEmail;
    private final List<InvoiceItem> items = new ArrayList<>();

    public Invoice(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void addItem(String name, int qty, double price) {
        items.add(new InvoiceItem(name, qty, price));
    }

    public double subtotal() {
        return items.stream().mapToDouble(i -> i.getPrice() * i.getQty()).sum();
    }

    public String getCustomerEmail() { return customerEmail; }
    public List<InvoiceItem> getItems() { return List.copyOf(items); }

    public static class InvoiceItem {
        private final String name;
        private final int qty;
        private final double price;
        public InvoiceItem(String name, int qty, double price) {
            this.name = name; this.qty = qty; this.price = price;
        }
        public String getName() { return name; }
        public int getQty() { return qty; }
        public double getPrice() { return price; }
    }
}
