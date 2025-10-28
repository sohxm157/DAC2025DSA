package org.cdac.singlylinkedlist;

import org.cdac.linkedlist.LinkedList;
import org.cdac.linkedlist.Node;

public class SinglyLinkedList<T> implements LinkedList<T> {

	Node head;
	Node current;
	
	@Override
	public void insertAtBegining(T element) {
		Node newNode = new Node(element);
		if(head == null)
			head = newNode;
			
		else
		{
			newNode.next = head;
			head = newNode;
		}
		
	}

	@Override
	public void insertAtEnd(T element) {
		
		current = head;
		Node newNode = new Node(element);
		while(current.next != null)
		{
			current = current.next;
		}
		current.next = newNode;
		
		
	}

	@Override
	public void insertAfterNode(Node prevNode,T element) {
		Node newNode = new Node(element);
		if(prevNode ==  null)
		{
			System.out.println("Can't insert after Null");
			return;
		}
		newNode.next = prevNode.next;
		prevNode.next = newNode;
		
	}

	@Override
	public void deleteAtBegining() {
		if(head == null)
		{
			System.out.println("Empty List");
		}
		else
		{
			head = head.next;
			
		}
		
	}

	@Override
	public void deleteAtEnd() {
		current = head;
		if(head==null || head.next == null)
		{
			head = null;
			System.out.println("List is Empty ");
		}	
		else
		{
			while(current.next.next != null)
			{
				current = current.next;
			}
			current.next = null;
		}
	}
	//add
	//delete
	//display
	//insert (pos ,data)
	// delete (all occur of n)

	@Override
	public void deleteNode(Node node) {
		
		current = head;
		if(current == null || node == null)
		{
			System.out.println("List is Empty or Node is Empty");
			return;
		}	
		
		if(head == node)
		{
			head = head.next;
			return;
		}
		
		while(current.next != null && current.next != node)
		{
			current = current.next;
		}
		
		
		
		
		if(current.next == node)
			current.next = node.next;
		
	}

	@Override
	public void deleteAtPosition(int position) {
		int count = 0 ; 
		current = head;
		while(current.next!=null)
		{
			if(count==position)
			{
				current.next=null;
			}
			count++;
			current =  current.next;
			
		}
		
		
	}
	
	@Override
	public void deleteAllOccurence(T data)
	{
		if(head ==  null)
		{
			System.out.println("List is Empty");
			return;
		}
		current = head;
		
		while(current != null )
		{
			if(current.data == data)
			{
//				System.out.println("accessed");
				deleteNode(current);
			}
			current = current.next;
		}
	}
	@Override
	public void display() {
		current = head;
		System.out.print("{");
		while(current != null)
		{
			System.out.print(current.data );
			
			if(current.next != null)
				System.out.print(", ");
			
			current = current.next;
		}
		System.out.println("}");
		
	}

	@Override
	public void reversePrint() {
		// TODO Auto-generated method stub
		
	}

}
