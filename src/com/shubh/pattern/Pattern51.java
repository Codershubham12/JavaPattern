package com.shubh.pattern;

public class Pattern51 {

	public static void main(String[] args) {
		int i,j,n=5;
		int x=(n*(n+1))/2;
		for(i=n;i>=1;i--)
		{
			for(j=n;j>=i;j--)
			{
				System.out.print(" "+x);
				x--;
			}
			System.out.println();
		}
		/*int i,j,n=15;
		for(i=1;i<=n;i++)
		{
			
			for(j=1;j<=i;j++)
			{
				System.out.print(" "+n); 
				n--;
				
			}
			
			System.out.println();
		}*/
	}
}
