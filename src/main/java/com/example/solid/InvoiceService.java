package com.example.solid;

public class InvoiceService {
    private final TaxPolicy taxPolicy;
    private final InvoiceRepository repository;
    private final EmailNotifier emailNotifier;
    private final PdfGenerator pdfGenerator;

    public InvoiceService(TaxPolicy taxPolicy,
                          InvoiceRepository repository,
                          EmailNotifier emailNotifier,
                          PdfGenerator pdfGenerator) {
        this.taxPolicy = taxPolicy;
        this.repository = repository;
        this.emailNotifier = emailNotifier;
        this.pdfGenerator = pdfGenerator;
    }

    public double calculateTotal(Invoice invoice) {
        double subtotal = invoice.subtotal();
        double tax = taxPolicy.apply(subtotal);
        return subtotal + tax;
    }

    public byte[] generatePdf(Invoice invoice) {
        return pdfGenerator.generate(invoice);
    }

    public void save(Invoice invoice) {
        repository.save(invoice);
    }

    public void notifyCustomer(Invoice invoice) {
        emailNotifier.sendEmail(invoice.getCustomerEmail(), "Su factura está lista");
    }
}
