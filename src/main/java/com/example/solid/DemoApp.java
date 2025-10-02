package com.example.solid;

public class DemoApp {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("cliente@correo.com");
        invoice.addItem("Producto: Farmacia", 3, 10.0);
        invoice.addItem("Producto: Ropa", 5, 5.0);
        invoice.addItem("Producto: Comida", 2, 5.0);

        InvoiceService service = new InvoiceService(
                new IVATax(),
                new InMemoryInvoiceRepository(),
                new SimpleEmailNotifier(),
                new SimplePdfGenerator()
        );

        System.out.println("Total: " + service.calculateTotal(invoice));
        service.save(invoice);
        service.notifyCustomer(invoice);
        System.out.println(new String(service.generatePdf(invoice)));
    }
}
