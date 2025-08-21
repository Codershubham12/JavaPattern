package com.shubh.pattern;

public class Pattern30 {
	
public static void main(String[] args) 
{
	int i,j,n=5;
	char ch='A';
	for(i=1; i<=n;i++)
	{
		for(j=1;j<=n;j++)
		{
			System.out.print(" "+ch);
			ch++;
		}
		System.out.println();
	}
}
}
