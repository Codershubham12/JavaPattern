package com.shubh.pattern;

public class Pattern50 {

	public static void main(String[] args) {
		int i,j,x=1,n=5;
		int y=n;
		int t1,t2,r1,r2;
		
		for(i=n;i>=1;i--)
		{
			t1=x;
			t2=y;
			r1=i;
			r2=i+1;
			
			for(j=n;j>=i;j--)//5
			{
				if((i+j)%2==1)
				{
					System.out.print(" "+t1);
				}
				else
				{
					System.out.print(" "+t2);	
				}
				t1=t1-r1++;
				t2=t2-r2++;
				
			}
			y=y+i-1;
			x=x+i;
			System.out.println();
		}
	}
}
