public class TaxCalculator {
    double taxRate = 0.18;

    double totalWithTax(double subtotal, double taxRate) {
        return subtotal + subtotal * taxRate;
    }
}
