package com.shubh.pattern;

public class Pattern39 {

	public static void main(String[] args) {
		int i,j,n=5,k;
		for(i=n;i>=1;i--)
		{
			k=i;
			for(j=i;j<=n;j++)
			{
				System.out.print(" "+j);
			}
			System.out.println();
		}
	}
}
