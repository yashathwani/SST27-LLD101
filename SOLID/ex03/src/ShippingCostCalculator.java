public class ShippingCostCalculator {
    private Shipment shipment;
    ShippingCostCalculator(Shipment shippingType) {
        this.shipment = shippingType;
    }
    public double cost(){
        return shipment.cost(); 
    }
}
