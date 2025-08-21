package com.shubh.pattern;

public class Pattern20 {

	public static void main(String[] args) {
		int n=5,i,j;
		for(i=1;i<=n;i++)
		{
			for(j=1;j<=n;j++)
			{
				System.out.print(" "+(i*j)%2);
			}
			System.out.println();
		}
	}
}


/*
  1 0 1 0 1
  0 0 0 0 0
  1 0 1 0 1
  0 0 0 0 0
  1 0 1 0 1
  
*/