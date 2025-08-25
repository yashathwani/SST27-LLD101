public class Bicycle extends Vehicle implements Pedal {

    @Override
    void start() {
        System.out.println("Bicycle is starting.");
    }

    @Override
    public void pedal(int effort) {
        System.out.println("Bicycle pedaled with effort: " + effort);
    }
}