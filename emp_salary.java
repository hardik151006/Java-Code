import java.util.Scanner;
class Emp
{
    Scanner sc=new Scanner(System.in);
    int id;
    String ename;
    float basic_sal,DA,HRA,total_sal;
    void accept()
     {
          System.out.print("Enter Emp ID:");
          id=sc.nextInt();
          System.out.print("Enter Emp Name:");
          ename=sc.next();
          System.out.print("Enter Basic Salary:");
          basic_sal=sc.nextFloat();
     }
    void calculate()
     {
          HRA=basic_sal*0.40f;
          DA=basic_sal*0.10f;
          total_sal=basic_sal+HRA+DA;
     }
    void disp()
     {
          System.out.println("Emp ID="+id);
          System.out.println("Emp Name="+ename);
          System.out.println("Emp Basic Salary="+basic_sal);
          System.out.println("Emp Home Rent Allowance="+HRA);
          System.out.println("Emp Dearness Allowance="+DA);
          System.out.println("Emp Total Salary="+total_sal);
     }
    public static void main(String args[])
    {  
         Emp ob=new Emp();
         ob.accept();
         ob.calculate();
         ob.disp();
    }
}