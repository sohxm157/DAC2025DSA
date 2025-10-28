package day2;

import java.util.Scanner;

public class AdvancedBrackets {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.printf("No of inputs you want to give ");
		int n = sc.nextInt();
//		String last="";
//		int lastIndex=0;
		
		String[] arr = new String[n];
		for(int i = 0 ; i < n ; i++)
		{
			System.out.print("Enter the element : ");
			arr[i]=sc.next();
		}
		
		FixedStackSize obj = new FixedStackSize(n);
		boolean exit = false;
		
//		String[] open = {"{","[","("};
//		String[] close = {"}","]",")"};
		
		for(String i : arr)
		{
			if(i.equals("(") || i.equals("[") || i.equals("{") || i.equals("<"))
			{
				obj.push(i);
			}
			else
			{
				if(obj.peek().equals("(")) 
				{
					if(i.equals(")"))
						obj.pop();
				}
				else if(obj.peek().equals("["))
				{
					if(i.equals("]"))
					{
						obj.pop();
					}
				}
				else if (obj.peek().equals("{"))
				{
					if(i.equals("}"))
					{
						obj.pop();
					}
				}
				else if (obj.peek().equals("<"))
				{
					if(i.equals(">"))
					{
						obj.pop();
					}
				}
				else {
					System.out.println("Invalid input");
					exit = true;
				}
			}
			
		}	
		
		if(obj.isEmpty()) 
		{
			if(!exit)
				System.out.println("All brackets are closed");
			
		}
		else
			System.out.println("Brackets are not closed");
			/*
			 * for (String o : open) { if(o.equals(i)) { last=i; obj.push(i); } }
			 * 
			 * for(String c : close) { if(c.equals(obj.peek())) { obj.pop(); } else {
			 * System.out.println("The order is not correct"); break; }
			 * 
			 * }
			 */
			
		
		
		
		sc.close();
	}
}
