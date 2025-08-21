package com.shubh.pattern;

public class Pattern31 {

	public static void main(String[] args) 
	{
		int i,j,n=5;
		char ch='A';
		for(i=0; i<n;i++)
		{
			for(j=0;j<n;j++)
			{
				
				System.out.print(" "+(char)(ch+i+j));
				
			}
			System.out.println();
		}
	}
}
