import java.util.*;
class Vowel
{
     public static void main(String args[])
     {
	   Scanner sc=new Scanner(System.in);
	   try
           {
		System.out.print("Enter 2 Numbers :");
		int r=sc.nextInt();
		int b=sc.nextInt();
		int c=r/b;
		System.out.print(c);
		int a[]=new int[5];
		a[0]=10;
		a[1]=10;
		a[2]=10;
		a[3]=10;
		a[4]=10;
		a[5]=10;
		a[6]=40;
           }
	   catch(InputMismatchException w)
	  {
		System.out.print(w);
          } 
   catch(ArrayIndexOutOfBoundsException e)
	  {
		System.out.print(e);
          }

     }
}