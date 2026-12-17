import java.util.Scanner;
class Emp
{
    int eid;
    String ename;
    float sal;
    void accept(int eid,String ename,float sal)
     {
          this.eid=eid;     // this.eid mhanje global cha variable ani eid mhane local cha variable
          this.ename=ename;
          this.sal=sal;
     }
   void disp()
    {
        System.out.println("Employee ID="+this.eid);
        System.out.println("Employee Name="+this.ename);
        System.out.println("Employee Salary="+this.sal);
    }
   public static void main(String args[])
    {
         int eid;
         String ename;
         float sal;
         Scanner sc=new Scanner(System.in);
         Emp e1=new Emp();
         System.out.println("Enter Employee Id :");
         eid=sc.nextInt();
         System.out.println("Enter Employee Name :");
         ename=sc.next();
         System.out.println("Enter Employee Salary :");
         sal=sc.nextFloat(); 
         e1.accept(eid,ename,sal);
         e1.disp();
    }
}