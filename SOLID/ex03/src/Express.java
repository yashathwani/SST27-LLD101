public class Express extends Shipment {

    Express(int weightKg)
    {
        super(weightKg);
    }
    @Override
    public double cost() {
        return 80 + 8 * weightKg;
    }
}
