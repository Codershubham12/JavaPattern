package com.shubh.pattern;

public class Pattern54 {

public static void main(String[] args) {
		
		int n=5,i,j,x=1;
		for(i=0;i<n;i++)
		{
			
			for(j=0;j<=i;j++)
			{
				System.out.print(" "+(x-i));
				x++;
				
			}
		System.out.println();
		}
	}
}
