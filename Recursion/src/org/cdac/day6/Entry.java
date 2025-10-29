package org.cdac.day6;

import java.util.Scanner;

public class Entry {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);		
		
		int m,n;
		System.out.print("Enter first number: "); m=sc.nextInt();
		System.out.print("Enter second number: "); n = sc.nextInt();
		
		System.out.println("Multiplication is : "+MultiplyUsingRecursion.Multiply(m,n));
		
		
		
		try {
			System.out.println("Quotient is : "+DivideUsingRecursion.Divide(m,n));
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	
	}

}
