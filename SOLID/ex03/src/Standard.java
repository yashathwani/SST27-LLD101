public class Standard extends Shipment {
    Standard(int weightKg){
        super(weightKg);
    }
    @Override
    public double cost() {
        return 50 + 5 * weightKg;
    }

}
