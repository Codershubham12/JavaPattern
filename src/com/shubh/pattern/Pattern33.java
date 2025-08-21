package com.shubh.pattern;

public class Pattern33 {

	public static void main(String[] args) {
		
		int i,j,n=5,x;
	
		for(i=1;i<=n;i++)
		{
			x=n-i;
			for(j=1;j<=n;j++)
			{
				System.out.print(" "+(char)(x+65));
				x=x+n;
			}
			System.out.println();
		}
	}
}
