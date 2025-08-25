

public class Demo01 {
    public static void main(String[] args) {
        new OrderService(new EmailClient()).checkout("a@shop.com", 100.0,0.18);
    }
}

    