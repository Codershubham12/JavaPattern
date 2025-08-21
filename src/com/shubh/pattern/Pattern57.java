package com.shubh.pattern;

public class Pattern57 {
public static void main(String[] args) {
	int i,j;
	int n1=0,n2=1,r=n1+n2;
	
	for(i=1;i<=5;i++)
	{
		for(j=1;j<=i;j++)
		{
			System.out.print(" "+r);
			r=n1+n2;
			n1=n2;
			n2=r;
			
		}
		System.out.println();
	}
}
}
