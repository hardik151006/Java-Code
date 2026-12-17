import java.util.Scanner;
class Student
{
   int rno;
   String name;
   float per;
   Scanner sc=new Scanner(System.in);
   void accept()
   {
       System.out.print("Enter Roll NO :");
       rno=sc.nextInt();
       System.out.print("Enter Name :");
       name=sc.next();
       System.out.print("Enter Percentage :");
       per=sc.nextFloat();
   }
  void disp()
   {
       this.accept();
       System.out.println("Roll Number= "+rno);
       System.out.println("Name= "+name);
       System.out.println("Percentage= "+per);
   }
 public static void main(String args[])
  {
        Student s=new Student();
         s.disp();
  }
}