package com.shubh.pattern;

public class Pattern25 {

	public static void main(String[] args) {
		int n=5,i,j;
		for(i=1;i<=n;i++)
		{
			for(j=1;j<=n;j++)
			{
				System.out.print(" "+j%2);
			}
			System.out.println();
		}
	}
}
