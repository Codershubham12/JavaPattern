package com.shubh.pattern;

public class Pattern53 {

	public static void main(String[] args) {
		
		int n=10,i,j,px;
		for(i=1;i<=n;i++)
		{
			px=1;
			for(j=1;j<=i;j++)
			{
				System.out.print(" "+px);
				px=px*(i-j)/j;//
				
			}
		System.out.println();
		}
	}
}
