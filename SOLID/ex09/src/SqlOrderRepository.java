public class SqlOrderRepository extends OrderRepostiory {
    void save(String id){ 
        System.out.println("Saved order " + id + " to SQL"); 
    }
}
