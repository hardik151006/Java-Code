/*  Product Inventory
Create a Product class.
Store:

Product ID
Product Name
Quantity
Price

Calculate:

Total Stock Value = Quantity × Price    */


import java.util.Scanner;
class Product
{  
    int id,qty,price;;
    String pname;
    Scanner sc=new Scanner(System.in);
   void accept()
  {
       System.out.print("Enter Product ID :");
       id=sc.nextInt();
       System.out.print("Enter Product  Name :");
       pname=sc.next();
       System.out.print("Enter Quantity :");
       qty=sc.nextInt();
       System.out.print("Enter Price of the Product :");
       price=sc.nextInt();
  }
  void calculate()
  {
       int stock=qty*price;
       System.out.printf("%s Product's Stock Value is %d\n",pname,stock);
  }
 public static void main(String args[])
   { 
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter Limit :");
          int n=sc.nextInt();
          Product ob[]=new Product[n];
	  int i;
          for(i=0;i<n;i++)
          {
               ob[i]=new Product();
               ob[i].accept();
          }
         for(i=0;i<n;i++)
         {
             ob[i].calculate();
         }
   }
}	