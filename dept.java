//Write a Java program to create base class of College and it's derived class Department. Accept and display info of both.

import java.util.Scanner;

class College
{
     int cid;
     String name,adrs;
     Scanner sc=new Scanner(System.in);
     void accept()
      {
           System.out.print("Enter College ID  :");
           cid=sc.nextInt();
           System.out.print("Enter College Name  :");
           name=sc.next();
           System.out.print("Enter College Address :");
           adrs=sc.next();
      }
}
class Department extends College
{
    int total;
    void accept1()
     {
         System.out.print("Enter Total Staff  :");
         total=sc.nextInt();
     }
    void disp()
     {
          System.out.println("College ID="+cid);
          System.out.println("College Name="+name);
          System.out.println("College Address="+adrs);
          System.out.println("Total Member's of Department="+total);
     }
   public static void main(String args[])
    {
         Department ob=new Department();
         ob.accept();
         ob.accept1();
         ob.disp();
    }
}