import java.util.Scanner;
class Student
{
    int rno,total,mrk1,mrk2,mrk3,mrk4,mrk5;
    float per;
    String sname,grade;
    void accept(int rno1,int m1,int m2,int m3,int m4,int m5,String sname1)
    {
         mrk1=m1;
         mrk2=m2;
         mrk3=m3;
         mrk4=m4;
         mrk5=m5;
         rno=rno1;
         sname=sname1;
    }
    void calculate()
    {
        total=mrk1+mrk2+mrk3+mrk4+mrk5;
        per=total/5;
        if(per>=90)
           grade="A+";
       else if(per>=75 && per<90)
           grade="A";
       else if(per>=60 && per<75)
           grade="B";
       else if(per>=40 && per<60)
           grade="C";
       else
           grade="F";
    }
   void disp()
   {
        System.out.println("Student Roll Number="+rno);
        System.out.println("Student Name="+sname);
        System.out.println("Total marks="+total);
        System.out.println("Student's Percentage="+per);
        System.out.println("Student's Grade="+grade);
   }
   public static void main(String args[])
     {
           Scanner sc=new Scanner(System.in);
           Student ob=new Student();
	 System.out.print("Enter Roll NO:");
         int rno=sc.nextInt();
	 System.out.print("Enter Name:");
	 String sname=sc.next();
	 System.out.print("Enter 5 subject marks:");
         int mrk1=sc.nextInt();
         int mrk2=sc.nextInt();
         int mrk3=sc.nextInt();
         int mrk4=sc.nextInt();
         int mrk5=sc.nextInt();
         ob.accept(rno,mrk1,mrk2,mrk3,mrk4,mrk5,sname);
         ob.calculate();
         ob.disp();
     }
}