public class Payment {
    double amount;
    PaymentProvider provider;

    public Payment(double amount, PaymentProvider provider) {
        this.amount = amount;
        this.provider = provider;
    }
}