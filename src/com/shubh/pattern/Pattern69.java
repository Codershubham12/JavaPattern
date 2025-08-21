package com.shubh.pattern;

public class Pattern69 {

	public static void main(String[] args) {
		int n=5;
		int i,j;
		for(i=0;i<n;i++)
		{
			for(j=i;j>=0;j--)
			{
				System.out.print(" "+(char)(j+65));
			}
			System.out.println();
		}
	}
}
