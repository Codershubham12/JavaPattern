package com.shubh.pattern;

public class Pattern70 {

	public static void main(String[] args) {
		int i,j,n=6;
		for(i=n;i>=0;i--)
		{
			for(j=i;j>=0;j--)
			{
				System.out.print(" "+'*');
			}
			System.out.println();
		}
	}
}
