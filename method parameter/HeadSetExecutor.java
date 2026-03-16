class HeadSetExecutor{

public static void main(String[] product){

System.out.println("main strated");
  String brand= HeadSet.getBrand();
  System.out.println("the HeadSet brand is "+ brand);
  
  double price=HeadSet.getPrice();
  System.out.println("the HeadSet price is "+ price);
  System.out.println("main ended");
  
  String colour=HeadSet.getColour();
  System.out.println("the HeadSet colour is "+ colour);
  return;
  
  }
  }