package com.shubh.pattern;

public class Pattern60 {

	public static void main(String[] args) {
		
		int i,j,n=6;
		for(i=0;i<n;i++)
		{
			for(j=0;j<=i;j++)
			{
				System.out.print(" "+(i%2));
			}
			System.out.println();
		}
	}
}
