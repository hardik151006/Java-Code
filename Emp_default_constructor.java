import java.util.Scanner;
class Emp
{
   int eid;
   String ename;
   float sal;
  Scanner sc=new Scanner(System.in);
   Emp()
   {
       System.out.print("Enter EMP ID  :");
       eid=sc.nextInt();
       System.out.print("Enter Emp  Name  :");
       ename=sc.next();
       System.out.print("Enter Salary  :");
       sal=sc.nextFloat();
   }
   void disp()
   { 
       System.out.println("Employee ID="+eid);
       System.out.println("Employee Name="+ename);
       System.out.println("Employee Salary="+sal);
   }
 public static void  main(String args[])
  {
       Emp e=new Emp();
       e.disp();
  }
} 