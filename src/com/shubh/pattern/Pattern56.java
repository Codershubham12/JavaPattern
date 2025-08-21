package com.shubh.pattern;

public class Pattern56 {

	public static void main(String[] args) 
	{
	
		int i,j,n=5,k;
		for(i=1;i<=n;i++)
		{
			k=i;
			for(j=1;j<=i;j++)
			{
				
				System.out.print(" "+k);
				if(j==1)
				k+=4;
				else if(j==2)
					k+=3;
				else if (j==3) k+=2;
				else  k+=1;
				
				
				
			}
			System.out.println();
		}
	}
}
