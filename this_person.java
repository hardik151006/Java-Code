import java.util.Scanner;
class Person
{
    int pid,age;
    String name,gender;
    void accept(int pid,String name,int age,String gender)
     {
         this.pid=pid;
         this.name=name;
         this.age=age;
         this.gender=gender;
     }
     void disp()
    {
        System.out.println("Person ID="+this.pid);
        System.out.println("Name="+this.name);
        System.out.println("Age="+this.age);
        System.out.println("Gender="+this.gender);
    }
    public static void main(String args[])
     {
           Scanner sc=new Scanner(System.in);
           Person ob=new Person();
            int pid,age;
            String name,gender;
            System.out.println("Enter Person ID :");
            pid=sc.nextInt();
            System.out.println("Enter Name :");
            name=sc.next();
            System.out.println("Enter Age :");
            age=sc.nextInt();
            System.out.println("Enter Gender :");
            gender=sc.next();
            ob.accept(pid,name,age,gender);
            ob.disp();
      }
}