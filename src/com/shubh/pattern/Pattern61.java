package com.shubh.pattern;

public class Pattern61 {
public static void main(String[] args) {
		
		int i,j,n=6;
		for(i=1;i<n;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print(" "+(j%2));
			}
			System.out.println();
		}
	}
}
