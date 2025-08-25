public class OrderService {
    double taxRate = 0.18;
    private NotificationClient notificationClient;

    public OrderService(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }
    void checkout(String customerEmail, double subtotal, double taxRate) {
        double total = new TaxCalculator().totalWithTax(subtotal, taxRate);
        notificationClient.send(customerEmail, "Thanks! Your total is " + total);
        System.out.println("Order stored (pretend DB).");
    }
}