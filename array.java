//Accept and display the even and odd count in N elements of array

import java.util.Scanner;
class Demo
{
   public static void main(String args[])
    {
           Scanner sc=new Scanner(System.in);
	   int i, n,  even_cnt=0, odd_cnt=0;
	   System.out.print("Enter limit  :");
           n=sc.nextInt();
	   int a[]=new int[n];
	   System.out.printf("Enter %d Elements  :",n);
	   for(i=0;i<n;i++)
	     {
		a[i]=sc.nextInt();
	     }
	   for(i=0;i<n;i++)
	    {
		if(a[i]%2==0)
		{
			even_cnt++;
		}
		else
		odd_cnt++;
	    }
/*	   for(i=0;i<n;i++)
	    {
		if(a[i]%2!=0)
		{
			odd_cnt++;
		}
	    }    */
	System.out.println("Even Count="+even_cnt);
	System.out.println("Odd Count="+odd_cnt);
    } 
}