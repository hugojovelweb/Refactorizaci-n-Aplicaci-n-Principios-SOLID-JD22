package com.example.solid;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvoiceServiceTest {

    @Test
    void calculatesTotalWithIVA() {
        Invoice inv = new Invoice("cliente@correo.com");
        inv.addItem("Producto A", 2, 10.0);
        TaxPolicy iva = new IVATax(0.13);
        InvoiceService service = new InvoiceService(iva, new InMemoryInvoiceRepository(), new SimpleEmailNotifier(), new SimplePdfGenerator());
        double total = service.calculateTotal(inv);
        assertEquals(22.6, total, 0.0001);
    }

    @Test
    void savesInvoiceInRepository() {
        Invoice inv = new Invoice("a@b.com");
        InvoiceRepository repo = new InMemoryInvoiceRepository();
        InvoiceService service = new InvoiceService(new IVATax(), repo, new SimpleEmailNotifier(), new SimplePdfGenerator());
        service.save(inv);
        assertEquals(1, repo.findAll().size());
    }

    @Test
    void generatesPdf() {
        Invoice inv = new Invoice("a@b.com");
        inv.addItem("X", 1, 5.0);
        InvoiceService service = new InvoiceService(new IVATax(), new InMemoryInvoiceRepository(), new SimpleEmailNotifier(), new SimplePdfGenerator());
        byte[] pdf = service.generatePdf(inv);
        assertTrue(new String(pdf).contains("Factura para: a@b.com"));
    }
}
