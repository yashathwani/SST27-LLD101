public class BasicPrinter extends Machine implements Printer {

    @Override
    public void repair() {
        System.out.println("Repairing Basic Printer...");
    }

    @Override
    public void print(String text) {
        System.out.println("Print: " + text);
    }
}
