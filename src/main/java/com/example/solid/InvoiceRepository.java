package com.example.solid;

import java.util.List;

public interface InvoiceRepository {
    void save(Invoice invoice);
    List<Invoice> findAll();
}
