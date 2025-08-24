public abstract class Shipment {
    int weightKg;

    Shipment(int weightKg) {
        this.weightKg = weightKg;
    }
    
    public abstract double cost();
}