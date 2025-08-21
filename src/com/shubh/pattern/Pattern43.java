package com.shubh.pattern;

public class Pattern43 {

	public static void main(String[] args) {
		int i,j,t;
		for(i=1;i<=5;i++)
		{
			t=i-1;
			for(j=1;j<=i;j++)
			{
				System.out.print(" "+(t+i));
				t+=2;
			}
			System.out.println();
		}
	}
}
