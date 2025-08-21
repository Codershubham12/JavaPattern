package com.shubh.pattern;

public class Pattern48
{
	public static void main(String[] args) {
		int i,j,t,x=1,y,n=5;
		for(i=n;i>=1;i--)//5//4
		{
			y=i;//5//4
			t=x;//1//6
			for(j=n;j>=i;j--)//5
			{
				System.out.print(" "+t);//1-6,2- 
				t=t-y;//1-5=4//6-4=2
				y++;//6//5
				
			}
			x=x+i;//1+5=6
			System.out.println();
		}
	}

}
