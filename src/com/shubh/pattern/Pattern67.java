package com.shubh.pattern;

public class Pattern67 {

	public static void main(String[] args) {
		int n=5;
		int i,j;
		for(i=n-1;i>=0;i--)
		{
			for(j=n-1;j>=i;j--)
			{
				System.out.print(" "+(char)(j+65));
			}
			System.out.println();
		}
	}
}
