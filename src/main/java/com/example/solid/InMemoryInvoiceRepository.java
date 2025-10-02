package com.example.solid;

import java.util.ArrayList;
import java.util.List;

public class InMemoryInvoiceRepository implements InvoiceRepository {
    private final List<Invoice> store = new ArrayList<>();
    @Override public void save(Invoice invoice) { store.add(invoice); }
    @Override public List<Invoice> findAll() { return List.copyOf(store); }
}
