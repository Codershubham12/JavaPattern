package com.shubh.pattern;

public class Pattern32 {

	public static void main(String[] args) 
	{
	   int n=5,i,j,x;
	   for(i=0;i<n;i++)
	   {
		   x=i;
		   for(j=0;j<n;j++)
		   { x+=n;
			   System.out.print((char)(x-n+65)+" ");
		   }
		   System.out.println();
	   }
		
	}

}
