/*Online Food Delivery

Store Order ID, Customer Name, Food Item, Amount.  */


import java.util.Scanner;
class Food 
{
    int order_id;
    String cust_name,food_name;
    float amt;
    Scanner sc=new Scanner(System.in);
    void accept()
    {
         System.out.print("Enter Order ID :");
         order_id=sc.nextInt();
         System.out.print("Enter Customer Name :");
         cust_name=sc.next();
         System.out.print("Enter Food Item to Order :");
         food_name=sc.next();
         System.out.print("Enter Amount :");
         amt=sc.nextFloat(); 
         System.out.println("============================");   
    }
    void disp()
    {
          System.out.println("============================");
          System.out.println("Order ID="+order_id);
          System.out.println("Customer Name="+cust_name);
          System.out.println("Food Name="+food_name);
          System.out.println("Amount="+amt);
    }
   public static void main(String args[])
     {
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter Limit :");
          int n=sc.nextInt();
          int i;
          Food ob[]=new Food[n];
          for(i=0;i<n;i++)
           {
                 ob[i]=new Food();
                 ob[i].accept();
            } 
          for(i=0;i<n;i++)
           {
                 ob[i].disp();
            }      
     }
}
