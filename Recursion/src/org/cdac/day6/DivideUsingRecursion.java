package org.cdac.day6;

import java.util.Scanner;

public class DivideUsingRecursion {

	
	public static int Divide(int dividend,int divisor) throws Exception
	{
		
		int sign =1;
		
		
		if(divisor == 0)
			throw new Exception("Undefined Value");
		
		
		if (divisor==1 )
			return dividend;
		
		
		if(dividend<0) 
		{
			if(divisor<0)
				{
					dividend=dividend*(-1);
					divisor=divisor*(-1);
					
				}
			else 
			{
				dividend=dividend*(-1);
				sign = -1;
			}
			
		}
		else
		{
			if(divisor<0)
			{
				divisor=divisor*(-1);
				sign = -1;

			}
		}
		
		if(dividend<divisor)
			return 0;
		
		int quotient = 1 + Divide(dividend - divisor, divisor);
			
		return sign*quotient;
	}
	
	
}
