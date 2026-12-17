import java.util.Scanner;
class Demo
{
     void multiply(int a,int b)
	{
	      System.out.println("1.Multiplication of 2 no="+a*b);
	}
     void multiply(float a,float b)
	{
	      System.out.println("2.Multiplication of 2 no="+a*b);
	}
     void multiply(double a,double b)
	{
	      System.out.println("3.Multiplication of 2 no="+a*b);
	}
     void multiply(int a,int b,int c)
	{
	      System.out.println("4.Multiplication of 3 no="+a*b*c);
	}
}
class Method
{
    public static void main(String args[])
     {
         Scanner sc=new Scanner(System.in);
         Demo ob=new Demo();
         System.out.print("Enter two numbers:");
         int a=sc.nextInt();
         int b=sc.nextInt();
         ob.multiply(a,b);
 	 System.out.print("Enter two numbers:");
         float c=sc.nextFloat();
         float d=sc.nextFloat();
         ob.multiply(c,d);
	System.out.print("Enter two numbers:");
         double e=sc.nextDouble();
         double f=sc.nextDouble();
         ob.multiply(e,f);
	System.out.print("Enter two numbers:");
         int g=sc.nextInt();
         int h=sc.nextInt();
         int i=sc.nextInt();
         ob.multiply(g,h,i);
     }
}