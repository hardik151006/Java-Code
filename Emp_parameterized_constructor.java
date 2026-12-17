import java.util.Scanner;
class Emp
{
   int eid;
   String ename;
   float sal;
  Scanner sc=new Scanner(System.in);
   Emp(int id,String name,float sal1)
   {
      eid=id;
      ename=name;
      sal=sal1;
   }
   void disp()
   { 
       System.out.println("Employee ID="+eid);
       System.out.println("Employee Name="+ename);
       System.out.println("Employee Salary="+sal);
   }
 public static void  main(String args[])
  {
       int eid;
      String ename;
      float sal;
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter EMP ID  :");
       eid=sc.nextInt();
       System.out.print("Enter Emp  Name  :");
       ename=sc.next();
       System.out.print("Enter Salary  :");
       sal=sc.nextFloat();
       Emp e=new Emp(eid,ename,sal);
       e.disp();
  }
} 