package com.example.solid;

public interface PdfGenerator {
    byte[] generate(Invoice invoice);
}

class SimplePdfGenerator implements PdfGenerator {
    @Override
    public byte[] generate(Invoice invoice) {
        StringBuilder sb = new StringBuilder();
        sb.append("Factura para: ").append(invoice.getCustomerEmail()).append("\n");
        for (Invoice.InvoiceItem it : invoice.getItems()) {
            sb.append(it.getName()).append(" x").append(it.getQty()).append(" = ").append(it.getPrice() * it.getQty()).append("\n");
        }
        sb.append("Subtotal: ").append(invoice.subtotal()).append("\n");
        return sb.toString().getBytes();
    }
}
