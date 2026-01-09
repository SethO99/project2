import java.util.Scanner;
public class OrderingState implements State{
    //@Override
    public void handle(pizzaOrdering order)
  {
      Scanner scanner = new Scanner(System.in);
      System.out.println("PIZZA TIME!");
      System.out.print("Enter your name: ");
      String name = scanner.nextLine();
order.setCustomerName(name);
//Pizza size      
      int choice=-1 ;
while(true){
  try{
       System.out.println("Pizza sizes (inches) Cost \r\n" + " 10” $10.99\r\n" + " 12” $12.99\r\n" + " 14” $14.99\r\n"+ " 16” $16.99"+ "\nWhat size pizza would you like? 10, 12, 14, or 16 (enter the number only):");
       String input = scanner.nextLine();
       choice = Integer.parseInt(input);
    
if(choice == 10){
  order.addCost(10.99);
  break;
}else if(choice == 12){
      order.addCost(12.99);
      break;
}else if(choice == 14){
      order.addCost(14.99);
      break;
}else if(choice == 16){
      order.addCost(16.99);
      break;
}
else{
      System.out.println("Invalid input. Please enter correct size");
    }
  }
  catch(NumberFormatException e){
    System.out.println("Invalid input. Please enter a number.");
  }
}
//crust      
String crust = " ";
 while(true){
   try{
     System.out.print("What type of Crust do you want? (H)Hand-tossed, (T) Thin-Crust,(D)Deep-dish: ");
     crust = scanner.nextLine();
if(crust == null || crust.trim().isEmpty()){
  throw new IllegalArgumentException("Invalid input. Please enter H, T, or D.");
}   
   crust = crust.trim().toUpperCase();
if(!crust.equals("H") && !crust.equals("T") && !crust.equals("D")){
  throw new IllegalArgumentException("Input Invalid. Please enter H, T, or D.");
} 
order.setCrust(crust);
 break;
   }catch(IllegalArgumentException e){
     System.out.println(e.getMessage());
     
   }catch(Exception e){
     System.out.println("An error occurred. Please try again.");
   }
   
 }     

order.setCrust(crust);


//TOPPINGS      
while(true){
 try{
   
 System.out.print("Any toppings? (Y/N): ");
 String input = scanner.nextLine();
 if(input == null || input.trim().isEmpty()){
   throw new IllegalArgumentException("Please Enter Y or N."); 
 }
 input = input.trim().toUpperCase();
 if(input.equals("Y")){
   //return true;
   break;
 }else if(input.equals("N")){
   //return false;
   break;
 }  else {
   throw new IllegalArgumentException("Please Enter Y or N"); 
 }
 }catch(IllegalArgumentException e){System.out.println(e.getMessage());
                                   } catch(Exception e){
                                     System.out.println("An error occurred. Please try again.");      
}
}
      
order.printSubtotal();
order.setState(new CookingState());
}






/*
private boolean yesNoInput(String message){
  String input=JOptionPane.showInputDialog(message);
return input.equalsIgnoreCase("Y");*/
}
//}


