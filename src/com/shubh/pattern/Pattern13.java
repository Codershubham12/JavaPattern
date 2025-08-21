package com.shubh.pattern;

public class Pattern13 {
	public static void main(String[] args) {
		int i,j,n=5,x,y;
		for(i=1;i<=n;i++)
		{
			x=i;//1
			y=n-i+1;// 5-1+=5
			for(j=1;j<=n;j++)// 
			{
				if(j%2==1)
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
