/*Write a java to create a Class Person(pid,pname,age,gender). Accept 5 person
Information and use default and parameterized construcor 
(Use this keyword and Constructor overloading*/


import java.util.Scanner;
class Person
{
    int pid,age;
    String pname,gender;
    Person()
    {
        pid=101;
        pname="Om";
        age=26;
        gender="Male";
    }
    Person(int pid, String pname, int age, String gender)
    {
        this.pid=pid;
        this.pname=pname;
        this.age=age;
        this.gender=gender;
    }
    void display()
    {
        System.out.println("Person ID: "+pid);
        System.out.println("Person Name: "+pname);
        System.out.println("Person Age: "+age);
        System.out.println("Person Gender: "+gender);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Person p1[]=new Person[5];
        for(int i=0;i<5;i++)
        {
            System.out.println("Enter Person ID: ");
            int pid=sc.nextInt();
            System.out.println("Enter Person Name: ");
            String pname=sc.next();
            System.out.println("Enter Person Age: ");
            int age=sc.nextInt();
            System.out.println("Enter Person Gender: ");
            String gender=sc.next();
            p1[i]=new Person(pid,pname,age,gender);
        }
        for(int i=0;i<5;i++)
        {
            p1[i].display();
        }
    }
}