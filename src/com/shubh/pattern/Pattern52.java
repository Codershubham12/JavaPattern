package com.shubh.pattern;

public class Pattern52 {

	public static void main(String[] args) {
		
		int i,j,n=10;
		int x=n,y,t;
		
		for(i=n;i>=1;i--)
		{
			t=x;
			y=i+1;
			
			for(j=n;j>=i;j--)
			{
				System.out.print(" "+t);
				t=t-y;
				y++;
		}
		x=x+i-1;
		System.out.println();
		}
	}
}
