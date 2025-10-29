package org.cdac.day6;

import java.util.Scanner;

public class MultiplyUsingRecursion {

	
	public static int Multiply(int m,int n)
	{
		
		int sign =1;
		if(n>m)  //if n is greater we will swap to optimise the calculation
		{
			int temp = m;
			m=n;
			n=temp;
		}
		
		
		if(m==0 || n ==0)
			return 0;
		if(m==1 && n!=1)
			return n;
		if (n==1 && m!=1)
			return m;
		
		
		if(m<0) 
		{
			if(n<0)
				{
					m=m*(-1);
					n=n*(-1);
					
				}
			else 
			{
				m=m*(-1);
				sign = -1;
			}
			
		}
		else
		{
			if(n<0)
			{
				n=n*(-1);
				sign = -1;

			}
		}
		
		
		
		
		int res = sign*(m+ Multiply(m,n-1));
		return res;
		
	}
	
	
}
