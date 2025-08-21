package com.shubh.pattern;

public class Pattern38 {

	public static void main(String[] args) {
		int i,j,n=5;
		for(i=n;i>0;i--)
		{
			for(j=n;j>=i;j--)
			{
				System.out.print(" "+j);
			}
			System.out.println();
		}
	}
}
