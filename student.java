import java.util.Scanner;
class Student
{
     int rno;
     String sname;
     float mark;
     void accept(int rno1,String sname1,float mark1)
      {
           rno=rno1;
           sname=sname1;
           mark=mark1;
      }
     void disp()
      {
          System.out.println("Roll NO="+rno);
          System.out.println("Name="+sname);
          System.out.println("Percentage="+mark);
      }
    public static void main(String s[])
    {
         Scanner sc=new Scanner(System.in);
         System.out.print("Enter Roll Number:");
         int rno=sc.nextInt();
	 System.out.print("Enter Name:");
         String sname=sc.next();
	 System.out.print("Enter Percentage:");
         float mark=sc.nextFloat();
	 Student ob=new Student();
         ob.accept(rno,sname,mark);
         ob.disp();
    }
}