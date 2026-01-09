public class pizzaOrdering{
  private State currentState;
  private double totalCost;
  private String customerName;
  private String Crust;
  
  public pizzaOrdering(){
    currentState = new OrderingState();  
  } 
  public void setState(State state){
    this.currentState  = state;
  }
  public void addCost(double amount){
    totalCost += amount;
    
  } 
  public void setCustomerName(String name){
    this.customerName = name; 
  }
  public String getCustomerName(){
    return customerName;
  }
  public void nextStep(){
    currentState.handle(this);
  } 
  public void setCrust(String crust){
    this.Crust = crust;
  }
  public void printSubtotal(){
    double tax = totalCost * 0.08875;
    double finalTotal = tax + totalCost;
    System.out.println("Subtotal: $"+String.format("%.2f",totalCost));  
   System.out.println("Tax: $" + String.format("%.2f",tax));
    System.out.println("Total: $ " + String.format("%.2f",finalTotal));

  }
  public State getState(){
    return currentState;
    
  }
  public double getTotalCost(){
    return totalCost;
  }

}