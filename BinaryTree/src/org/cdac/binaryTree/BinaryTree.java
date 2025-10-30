package org.cdac.binaryTree;

import java.util.Scanner;

public class BinaryTree<T> {

	private BTNode<T> root;
	int count; //count total nodes
	int leafcount;
	int Tcount;

	public BinaryTree() {
		root = null;
	}

	public void createTree(int n)
	{
		Scanner sc = new Scanner(System.in);
		BTNode<T> node = new BTNode(0);
		for (int i = 0; i<n ; i++)
		{
			
			
			if(i==0)
			{	
				System.out.println("Enter the data");
				T data = (T)sc.nextLine();
				node =new BTNode<>(data);
				root = node;
			}
			
			else
			{
				System.out.println("LeftNode data of  "+root.data);
				T leftData = (T)sc.nextLine();
				BTNode<T> left =new BTNode<>(leftData);	
				
				if(left != null)
					root.leftChild = left;
				
				
				System.out.println("RightNode data of "+root.data);
				T rightData = (T)sc.nextLine();
				BTNode<T> right =new BTNode<>(rightData);	
				
				if(right != null)
					root.rightChild = right;
				
				
				if(root.leftChild !=null)
					root = root.leftChild;
				else
					root= root.rightChild;
			}
		}
		
		root = node;
	}

	public void createNode()
	{
		BTNode<Integer> n1 = new BTNode(5);
		BTNode<Integer> n2 = new BTNode(10);
		BTNode<Integer> n3 = new BTNode(10);
		BTNode<Integer> n4 = new BTNode(6);
		
		n1.rightChild = n4;
		n1.leftChild = n2;
		n2.leftChild = n3;
		
		root = (BTNode<T>) n1;
	}
	
//	For Leave Nodes
	
	public int countLeafNodes()
	{
		return countLeafNodes(root);
	}
	
	private int countLeafNodes(BTNode<T> root)
	{
		
		if (root == null)
			return 0;
		
		
		if (root.leftChild == null && root.rightChild == null)
			{
				leafcount++;
			}
		
		if (root.leftChild != null)
		{
			
			countLeafNodes(root.leftChild);
		}

	
		if (root.rightChild != null)
		{
			
			countLeafNodes(root.rightChild);
		}

		return leafcount;
	}
	
	//For count
	
	public int countNodes()
	{
		
		
		return countNodes(root); 
	}
	
	
		
	private int countNodes(BTNode<T> root)
	{
		count++;
		
		if (root == null)
			return 0;
		
		
		if (root.leftChild != null)
			{
				
				countNodes(root.leftChild);
			}

		
		if (root.rightChild != null)
		{
			
			countNodes(root.rightChild);
		}
		
		
		return count;
	}

//	to count specific nodes
	
	public int CountNodesWithValue(T value)
	{
		return CountNodesWithValue(value , root);
	}
	
	private int CountNodesWithValue(T value, BTNode<T> root)
	{
		if(root  == null)
			 return 0;
		
		if(root.leftChild != null )
		{
			if(root.leftChild.data == value)
			{
				Tcount++;
			};
			CountNodesWithValue(value, root.leftChild);
		}
		
		if(root.rightChild != null )
		{
			if(root.rightChild.data == value)
			{
				Tcount++;
			}
			CountNodesWithValue(value, root.rightChild);
		}
		
		
		return Tcount;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	--------------------------------- //
	
	//For Traversal of Binary Tree
	private void printUsingInorder(BTNode<T> root) {
		if (root == null)
			return;

		if (root.leftChild != null)
			printUsingInorder(root.leftChild);

		System.out.print(root.data + " ");

		if (root.rightChild != null)
			printUsingInorder(root.rightChild);

	}

	private void printUsingPreorder(BTNode<T> root) {
		if (root == null)
			return;

		System.out.print(root.data + " ");

		if (root.leftChild != null)
			printUsingPreorder(root.leftChild);

		if (root.rightChild != null)
			printUsingPreorder(root.rightChild);

	}

	private void printUsingPostorder(BTNode<T> root) {
		if (root == null)
			return;

		if (root.leftChild != null)
			printUsingPostorder(root.leftChild);

		if (root.rightChild != null)
			printUsingPostorder(root.rightChild);

		System.out.print(root.data + " ");

	}

	// Wrapper for the printUsingInorder
	public void printUsingInorder() {

		printUsingInorder(root);
		System.out.println();
	}

	// Wrapper for the printUsingInorder
	public void printUsingPreorder() {
		printUsingPreorder(root);
		System.out.println();
	}

	// Wrapper for the printUsingPostorder
	public void printUsingPostorder() {
		printUsingPostorder(root);
		System.out.println();
	}

}
