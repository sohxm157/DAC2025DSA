package org.cdac.binaryTree;

import java.util.Scanner;

public class Entry {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in))
		{
			BinaryTree bt = new BinaryTree();
			
//			System.out.println("Enter the no of nodes in Binary Tree");
//			int n = sc.nextInt();
			//bt.createTree(n);
			
			bt.createNode();
			
			
			
			
			
			
			bt.printUsingInorder();
			
			bt.printUsingPreorder();
			
			bt.printUsingPostorder();
			
			System.out.println(bt.countNodes());
			
			System.out.println(bt.countLeafNodes());
			
			System.out.println(bt.CountNodesWithValue(10));
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
