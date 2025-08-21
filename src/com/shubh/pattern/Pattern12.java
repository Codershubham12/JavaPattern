package com.shubh.pattern;

public class Pattern12 {
	public static void main(String[] args) {
		int i,j,k=1;
		for(i=1;i<=5;i++)
		{
			for(j=1;j<=5;j++)
			{
				System.out.print(k+" ");
				k+=5;
				
			}
			k=i+1;
			System.out.println();
		}

	} 
}
