public class PizzaOrderStateTest2{
  public static void main(String[] args){
    pizzaOrdering order = new pizzaOrdering();
  order.addCost(10.99);
  order.addCost(1.25);
order.addCost(1.25);

double total = 10.99 + 2 * 1.25;
assert order.getTotalCost() == total : "Test failed: total cost should be " + total;

   System.out.println("All tests passed.");
    
    
    
    
    
    
    
    
    
    
    
    
    }
}