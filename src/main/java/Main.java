
public class Main{
  public static void main(String[] args){
    System.out.println("Thank you for ordering pizza from Seth's best pizza");
    pizzaOrdering order = new pizzaOrdering();
    order.nextStep();
    order.nextStep();
    order.nextStep();
    order.nextStep();
   // System.out.println("Thank you for ordering pizza from Seth's best pizza");

    System.out.println("Testing State Transition");
    PizzaOrderStateTest1.main(args);
    System.out.println("Test Complete");
    
  }
}