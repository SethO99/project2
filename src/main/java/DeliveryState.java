public class DeliveryState implements State{
    //@Override
    public void handle(pizzaOrdering order){
        System.out.println("Pizza delivered to " + order.getCustomerName());
    }
}