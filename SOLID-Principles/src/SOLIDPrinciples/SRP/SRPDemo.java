/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SOLIDPrinciples.SRP;

/*
 * Topic: Single Responsibility Principle.
 * Problem: A class should have only one reason to change, so business logic and presentation logic should not be mixed.
 * Core Entities: Invoice, InvoiceCalculator, and InvoicePrinter.
 * Important 1: When one class calculates, prints, saves, and validates everything, maintenance becomes harder.
 * Important 2: SRP does not mean tiny classes everywhere; it means each class should own one clear responsibility.
 * Interview Focus: This is the easiest SOLID principle to explain with a practical Java example.
 */
public class SRPDemo {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("INV-101", 4, 250.0);
        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoicePrinter printer = new InvoicePrinter();

        double total = calculator.calculateTotal(invoice);
        printer.print(invoice, total);
    }
}

record Invoice(String invoiceId, int quantity, double unitPrice) {
}

class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        return invoice.quantity() * invoice.unitPrice();
    }
}

class InvoicePrinter {
    public void print(Invoice invoice, double total) {
        System.out.println("Invoice: " + invoice.invoiceId());
        System.out.println("Total: " + total);
    }
}
