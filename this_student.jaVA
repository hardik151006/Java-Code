import java.util.Scanner;
class Student
{
    int rno;
    String name;
    float per;
    void accept(int rno,String name,float per)
     {
         this.rno=rno;
         this.name=name;
         this.per=per;
     }
     void disp()
    {
        System.out.println("Roll NO="+this.rno);
        System.out.println("Name="+this.name);
        System.out.println("Percentage="+this.per);
    }
    public static void main(String args[])
     {
           Scanner sc=new Scanner(System.in);
           Student ob=new Student();
            int rno;
            String name;
            float per;
            System.out.println("Enter Roll NO :");
            rno=sc.nextInt();
            System.out.println("Enter Name :");
            name=sc.next();
            System.out.println("Enter Percentage :");
            per=sc.nextFloat();
            ob.accept(rno,name,per);
            ob.disp();
      }
}