public class PizzaOrderStateTest1{
  public static void main(String[] args){
    pizzaOrdering order = new pizzaOrdering();
  
//Testing Initial State
assert order.getState() instanceof OrderingState :"Test failed: initial state should be OrderingState";
//Testing State Transition from OrdWhateringState to CookingState
    order.setState(new CookingState());
 assert order.getState() instanceof CookingState :"Test failed: state should be CookingState";   
//Testing ready state
order.setState(new finishedState());
    assert order.getState() instanceof finishedState :"Test failed: state should be finishedState";
    
System.out.println("All tests passed.");
    






    
    
  }
}