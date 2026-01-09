public class finishedState implements State{
  //@Override
  public void handle(pizzaOrdering order){
    System.out.println("Pizza is finished and ready for delivery ");
    order.setState(new DeliveryState());
  }
}