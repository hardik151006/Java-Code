import java.util.Scanner;

interface Area
{
    void area();
}
interface Circumference
{
    void circum();
}


class Circle implements Area,Circumference
{
     Scanner sc=new Scanner(System.in);
     public void area()
     {
	   System.out.print("Enter Radius :");
	   double r=sc.nextDouble();
	   double a=3.14*r*r;
	   System.out.println("Area of Circle="+a);
     }
     public void circum()
     {
	   System.out.print("Enter Radius :");
	   double r=sc.nextDouble();
	   double c=2*3.14*r;
	   System.out.println("Circumference of Circle="+c);
     }
    public static void main(String args[])
     {
	   Circle ob=new Circle();
	   ob.area();
           ob.circum();
     }
}