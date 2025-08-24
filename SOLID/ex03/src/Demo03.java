public class Demo03 {
    public static void main(String[] args) {
        Shipment standard = new Standard(2);
        ShippingCostCalculator ans = new ShippingCostCalculator(standard);
        System.out.println(ans.cost());
    }
}
