package com.shubh.pattern;

public class Pattern15 {

	public static void main(String[] args) {
		
		int x,y,n=5,i,j;
		for(i=1;i<=n;i++)
		{
			x=i;
			y=n-i+1;
			for(j=1;j<=n;j++) {
				if(j%2==0)
				{
					System.out.print(" "+x); //1
				}
				else
				{
					System.out.print(" "+y);
				}
				x=x+n;
				y=y+n;
			}
			System.out.println();
		}
	}
}
