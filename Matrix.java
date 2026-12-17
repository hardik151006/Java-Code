//Write a java program to display transpose of given matrix. 

import java.util.Scanner;
class Matrix
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number Rows :");
		int n=sc.nextInt();
		System.out.print("Enter Number Columns :");
		int m=sc.nextInt();
		int a[][]=new int[n][m];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)x
			{
				a[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(a[j][i]+"  ");
			}
			System.out.printf("\n");
		}
	}
}