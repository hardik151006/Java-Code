/* Create a class Employee(id,name,salary) Store information of N employees using an array of objects 
and display employees whose salary is greater than 30000   */



import java.util.Scanner;
class Emp
{
     int id;
     String name;
     float sal;
     Scanner sc=new Scanner(System.in);
     void accept()
     {
          System.out.print("Enter Employee ID  :");
          id=sc.nextInt();
          System.out.print("Enter Employee Name   :");
          name=sc.next();
          System.out.print("Enter Employee Salary  :");
          sal=sc.nextFloat();
     }
     void disp()
      {
           System.out.println("Employee ID="+id);
           System.out.println("Employee Name="+name);
           System.out.println("Employee Salary="+sal);
      }
     public static void main(String args[])
      {
	   int n,i;
          Scanner sc=new Scanner(System.in);
          System.out.print("Enter Number of Students  :");
          n=sc.nextInt();
          Emp ob[]=new Emp[n];
          for(i=0;i<n;i++)
           {
		ob[i]=new Emp();
                ob[i].accept();
	   }
          for(i=0;i<n;i++)
           {
		if(ob[i].sal>=30000)
		{
                    ob[i].disp();
		}
	   }
      }
}