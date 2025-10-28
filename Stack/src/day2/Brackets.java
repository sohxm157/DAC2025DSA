package day2;

import java.util.Scanner;

public class Brackets {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.printf("No of inputs you want to give ");
		int n = sc.nextInt();
		
		String[] arr = new String[n];
		for(int i = 0 ; i < n ; i++)
		{
			System.out.print("Enter the element : ");
			arr[i]=sc.next();
		}
		
		FixedStackSize obj = new FixedStackSize(n);
		
		for(int i = 0; i<arr.length; i++)
		{
			if(arr[i].equals("("))
				obj.push("(");
			else 
				obj.pop();
		}
		if(obj.isEmpty())
			System.out.println("The order was correct ");
		else 
			System.out.println("The order wasn't correct");
		
		sc.close();
	}
}
