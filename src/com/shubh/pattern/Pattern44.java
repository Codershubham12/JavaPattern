package com.shubh.pattern;

public class Pattern44 {

	public static void main(String[] args) {
		int i,j,k=0,n=4;
		for(i=1;i<=n;i++)
		{
			k+=i;
			for(j=k;j>k-i;j--)
			{
				System.out.print(" "+j);
			}
			System.out.println();
		}
	}
}
