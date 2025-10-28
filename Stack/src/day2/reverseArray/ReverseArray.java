package day2.reverseArray;

import java.util.Arrays;

public class ReverseArray {
	
	public static void main(String[] args)
	{
		
		int[] arr= {1,2,3,4,5,6,7,8};
		System.out.println("Before reversing : "+Arrays.toString(arr));
		FixedStackSize obj = new FixedStackSize(10);
		reverseArr(arr,obj);
		System.out.println("After reversing : "+Arrays.toString(arr));
		
		
		
		
	}
	public static void reverseArr(int[]arr, FixedStackSize s)
	{
		for(int i: arr)
		{
			s.push(i);
		}
		
		int i =0;
		
				
		while(!s.isEmpty())
		{
			arr[i]=s.pop();
			i++;
		}
	}
}
