public class OrderController {

    private OrderRepostiory orderRepostiory;
    OrderController(OrderRepostiory orderRepostiory)
    {
        this.orderRepostiory = orderRepostiory;

    }
    void create(String id){
        orderRepostiory.save(id);
        System.out.println("Created order: " + id);
    }
}