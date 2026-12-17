import java.util.Scanner;
class College
{
    Scanner sc=new Scanner(System.in);
     int cno;
     String cname;
    College()
     {
	 System.out.print("Enter College Code  :");
	 cno=sc.nextInt();
	 System.out.print("Enter College Name  :");
	 cname=sc.next();
     }
    void disp1()
     {
	 System.out.println("College Code="+cno);
	 System.out.println("College Name="+cname);
     }
}
class Dept extends College
{
Scanner sc=new Scanner(System.in);
    String dname;
    Dept()
    {
	System.out.print("Enter Department Name :");
	dname=sc.next();
    }
    void disp2()
    {
	System.out.println("Department Name="+dname);
    }
}
class Department extends College
{
Scanner sc=new Scanner(System.in);
    String name;
    Department()
    {
	System.out.print("Enter Department Name :");
	name=sc.next();
    }
    void disp3()
    {
	System.out.println("Department Name="+name);
    }
}
class Student1 extends Dept
{
Scanner sc=new Scanner(System.in);
     int cnt;
    Student1()
    {
	System.out.printf("Enter Student Count of %s Department :",dname);
	cnt=sc.nextInt();
    }
    void disp4()
    {
	System.out.printf("Student Count of %s Department=%d",dname,cnt);
    }
}
class Student2 extends Department
{
Scanner sc=new Scanner(System.in);
int count;
   Student2()
   {
	System.out.printf("Enter Student count of %s Department  :",name);
        count=sc.nextInt();
   }
   void disp5()
   {
	System.out.printf("Student Count of %s department=%d",name,count);
   }
}
class Main
{
    public static void main(String args[])
    {
	Student1 ob=new Student1();
        ob.disp1();
	ob.disp2();
	ob.disp4();
	System.out.printf("\n\n--------------------------------------------------\n\n");
	Student2 ob1=new Student2();
      //  ob1.disp1();
        ob1.disp3();
        ob1.disp5();
    }
}