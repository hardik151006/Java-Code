/*Write a Java program to create a base class Department(dept_name) and its derived class Employee(E_id,ename,sal,designation). Accept and display information using Single inheritance*/

import java.util.Scanner;
class Company
{
      
      String name,adrs;
}
class Department extends Company
{
    String dname;
    Scanner sc=new Scanner(System.in);
    void accept()
     {
          System.out.print("Enter Department Name  :"); 
          dname=sc.next();
     }
}
class Employee extends Department
{
    
}