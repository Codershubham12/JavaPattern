package com.shubh.pattern;

public class Pattern45 
{

	public static void main(String[] args) {
		int i,j,n=5,x=1;
		for(i=n;i>=1;i--)
		{
			for(j=n;j>=i;j--)
			{
				System.out.print(" "+x);
				x+=2;
			}
			System.out.println();
		}
	}
}
