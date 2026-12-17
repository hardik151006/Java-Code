/*College Management
Create interface Student with studentDetails().
Create interface Exam with calculateResult().
Create interface Sports with sportsDetails().
Create class CollegeStudent implementing all three interfaces.
Accept marks for 3 subjects and calculate percentage.    */


import java.util.Scanner;
interface Student
{
    void acceptstud();
}
interface Exam
{
     void calculate();
}
interface Sports
{
     void sportdetails();
}
class College implements Student,Exam,Sports
{
Scanner sc=new Scanner(System.in);
public void acceptstud()
{
    System.out.println("Enter Student ID: ");
    int sid=sc.nextInt();
    System.out.println("Enter Student Name: ");
    String sname=sc.next();
    System.out.println("Student ID: " + sid);
    System.out.println("Student Name: " + sname);
} 
public void calculate()
{
    System.out.println("Enter marks for 3 subjects: ");
    int m1=sc.nextInt();
    int m2=sc.nextInt();
    int m3=sc.nextInt();
    float percentage=(m1+m2+m3)/3;
    System.out.println("Percentage: " + percentage);
}
public void sportdetails()
{
    System.out.println("Enter Sports Name: ");
    String sname=sc.next();
    System.out.println("Enter Sports Position: ");
    String position=sc.next();
    System.out.println("Sports Name: " + sname);
    System.out.println("Sports Position: " + position);
}
public static void main(String args[])
{
    College c=new College();
    c.acceptstud();
    c.calculate();
    c.sportdetails();
}
}