package model;

public class InvoiceNotifier {

    public void sendByEmail(Invoice invoice, String email) {
        InvoiceFormatter formatter = new InvoiceFormatter();
        String formattedInvoice = formatter.format(invoice);

        // Simulação de envio de e-mail
        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
    }
}
