public class Upi implements PaymentProvider {

    @Override
    public String pay(double amount) {
        // Implement UPI payment logic here
        return "Paid via UPI: " + amount;
    }
}
