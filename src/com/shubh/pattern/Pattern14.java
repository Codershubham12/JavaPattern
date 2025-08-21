package com.shubh.pattern;

public class Pattern14 {
public static void main(String[] args) {
	
	int x,y,n=5,i,j;
	for(i=1;i<=n;i++)
	{
		x=n-i+1;
		for(j=1;j<=n;j++) {
			System.out.print(" "+x);
			x=x+n;
		}
		System.out.println();
	}
}
}
