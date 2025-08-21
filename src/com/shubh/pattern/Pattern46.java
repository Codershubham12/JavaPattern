package com.shubh.pattern;

public class Pattern46 {

	public static void main(String[] args) {
		int i,j,t=2;
		for(i=1;i<=5;i++)
		{
			
			for(j=1;j<=i;j++)
			{
				System.out.print(" "+t);
				t+=2;
			}
			System.out.println();
		}
	}
}
