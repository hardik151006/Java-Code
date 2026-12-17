import java.util.Scanner;
class College
{
    int id;
    String cname,adrs;
    Scanner sc=new Scanner(System.in);
    void accept()
    {
        System.out.print("Enter Company ID  :");
        id=sc.nextInt();
        System.out.print("Enter Company Name  :");
        cname=sc.next();
        System.out.print("Enter Company Address  :");
        adrs=sc.next();
    }
}
class Department extends College
{
    String dname;
    void accept1()
    {
        System.out.print("Enter Department Name  :");
        dname=sc.next();
    }
}
class Student extends Department
{
    int sid;
    String sname;
    float per;
    void accept2()
    {
        System.out.print("Enter Roll NO  :");
        sid=sc.nextInt();
        System.out.print("Enter Name  :");
        sname=sc.next();
        System.out.print("Enter Percentage  :");
        per=sc.nextFloat();
    }
    void display()
    {
        System.out.println("=====================");
        System.out.println("------College Information------");
        System.out.println("College ID="+id);
        System.out.println("College Name="+cname);
        System.out.println("College Address="+adrs);
        System.out.println("=====================");
        System.out.println("------Department Information------");
        System.out.println("Department Name="+dname);
        System.out.println("=====================");
        System.out.println("------Student Information------");
    }
    void disp()
    {
        System.out.println("Roll number="+sid);
        System.out.println("Name="+sname);
        System.out.println("Percentage="+per);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,i;
        System.out.print("Enter Limit:");
        n=sc.nextInt();
        Student ob[]=new Student[n];
        Student temp=new Student();
        temp.accept();
        temp.accept1();
        for(i=0;i<n;i++)
        {
            ob[i]=new Student();
            ob[i].id=temp.id;
            ob[i].cname=temp.cname;
            ob[i].adrs=temp.adrs;
            ob[i].dname=temp.dname;
            ob[i].accept2();
        }
        temp.display();
        for(i=0;i<n;i++)
        {
            ob[i].disp();
        }
    }
}