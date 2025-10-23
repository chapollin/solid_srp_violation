package view;

import model.Invoice;
import model.Item;
import model.InvoiceNotifier;

public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Marcos Daniel");
        invoice.addItem(new Item("Produto A", 2, 50));
        invoice.addItem(new Item("Produto B", 3, 30));

        InvoiceNotifier notifier = new InvoiceNotifier();
        notifier.sendByEmail(invoice, "marcos@email.com");
    }
}
