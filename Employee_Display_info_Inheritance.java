/*Write a Java program to create a base classCompany(id,name,address) its Derived class Department(dept_name) and its derived class Employee(E_id,ename,sal,designation). Accept and display information using Multi-level inheritance

Display information of Company and Department at once and Display N employees......


*/

import java.util.Scanner;
class Company
{
	  Scanner sc=new Scanner(System.in);
      int id;
      String name,adrs;
	  void accept()
	  {
		  System.out.printf("======Enter Company Information======\n");
		  System.out.print("Enter Company ID :");
		  id=sc.nextInt();
		  System.out.print("Enter Company Name :");
		  name=sc.next();
		  System.out.print("Enter Company Address :");
		  adrs=sc.next();
	  }
}
class Department extends Company
{
    String dname;
    Scanner sc=new Scanner(System.in);
    void accept1()
     {
		  System.out.printf("======Enter Department Information======\n");
          System.out.print("Enter Department Name  :"); 
          dname=sc.next();
     }
}
class Employee extends Department
{
	int eid,sal;
	String ename,desig;
    Scanner sc=new Scanner(System.in);
	void accept2()
	{
		System.out.printf("======Enter Employee Information======\n");
		System.out.print("Enter Employee ID  :");
		eid=sc.nextInt();
		System.out.print("Enter Employee Name  :");
		ename=sc.next();
		System.out.print("Enter Employee Salary  :");
		sal=sc.nextInt();
		System.out.print("Enter Employee Designation  :");
		desig=sc.next();
	}
	void display()
	{
		System.out.println("\n======================");
		System.out.println("----Company Information----");
		System.out.println("Company ID ="+id);
		System.out.println("Company Name ="+name);
		System.out.println("Company Address ="+adrs);
		System.out.println("======================");
		System.out.println("----Department Information----");
		System.out.println("Department Name ="+dname);
		System.out.println("======================");
		System.out.println("----Employee Information----");
	}
	void disp()
	{
		System.out.println("Employee ID ="+eid);
		System.out.println("Employee Name ="+ename);
		System.out.println("Employee Salary ="+sal);
		System.out.println("Employee Designation ="+desig);
	}
	public static void main(String args[])
	{
                int n,i;
		Scanner sc=new Scanner(System.in);
                System.out.print("Enter number of Employee's  :");
                n=sc.nextInt();
		Employee ob[]=new Employee[n];
		Employee t=new Employee();
                t.accept();
                t.accept1();
                for(i=0;i<n;i++)
		{
			ob[i]=new Employee();
			ob[i].id = t.id;
			ob[i].name = t.name;
			ob[i].adrs = t.adrs;
			ob[i].dname = t.dname;
			ob[i].accept2();
		}
		t.display();
		for(i=0;i<n;i++)
		{
			ob[i].disp();
		}
	}
}