public class CookingState implements State{
    //@Override
    public void handle(pizzaOrdering order){
      System.out.println("Cooking pizza for " + order.getCustomerName());
System.out.println("Please wait for the pizza" ); 
        order.setState(new finishedState());
    
    
    
    
    
    }
}