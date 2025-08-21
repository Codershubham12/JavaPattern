package com.shubh.pattern;

public class Pattern71 {

	public static void main(String[] args) {
		
		int i,j,n=5,k=1;
		for(i=n;i>=0;i--)
		{
			for(j=i;j>=0;j--)
			{
				System.out.print(" "+k);
			}
			System.out.println();
			k++;
		}
	}
}
