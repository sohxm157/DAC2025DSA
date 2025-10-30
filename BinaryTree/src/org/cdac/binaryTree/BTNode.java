package org.cdac.binaryTree;

public class BTNode <T>{
	public BTNode leftChild;
	public BTNode rightChild;
	public T data;
	
	public BTNode(T data)
	{
		leftChild = null;
		rightChild = null;
		this.data = data;
	}
}
