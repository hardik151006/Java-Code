import java.util.Scanner;
class Student
{
      public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Limit :");
		int n=sc.nextInt();
		int a[]=new int[n];
		int s=0;
		System.out.print("Enter %d Elements"+n);
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
			s=s+a[i];
		}
		int avrg=(int)s/n;
		System.out.println("Average="+avrg);
	}
}