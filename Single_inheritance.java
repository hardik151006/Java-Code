import java.util.Scanner;
class Parent
{
    String name;
    Scanner sc=new Scanner(System.in);
    void show()
     {
        System.out.print("Enter First Name :");
        name=sc.next();
     }
     void disp()
     {
        System.out.printf("%s\t",name);
     }
} 
class Child extends Parent
{
     String name;
     Scanner sc=new Scanner(System.in);
     void accept()
     {
        System.out.print("Enter Last Name :");
        name=sc.next();
     }
    void disp1()
     {
        System.out.printf("%s   ",name);
     }
    public static void main(String args[])
     {
         Child c=new Child();
         c.show();
         c.accept();
         c.disp();
         c.disp1();
     }
}