package org.cdac.doublylinkedlist;

import org.cdac.linkedlist.LinkedList;
import org.cdac.linkedlist.Node;

public class DoublyLinkedList<T> implements LinkedList<T>{
	Node head;
	Node current;
	Node tail;
	
	
	@Override
	public void insertAtBegining(T element) {
		Node newNode = new Node(element);
		if(head==null || tail == null)
		{
			head=tail=newNode;
		}
		else
		{
			newNode.next = head ;
			head.previous = newNode;
			head = newNode;
			
		}
		
		
	}

	@Override
	public void insertAtEnd(T element) {
		Node newNode = new Node(element);
		if(head==null || tail == null)
		{
			head=tail=newNode;
		}
		else
		{
			
			newNode.previous = tail;
			tail.next= newNode;
			tail = newNode;
		}
		
		
		
	}

//	Required Check
	@Override
	public void insertAfterNode(Node prevNode,T element) {
		Node newNode = new Node(element);
		
		if(prevNode == head )
		{
			insertAtBegining(element);
		}
		
		if(prevNode.next == tail)
		{
			insertAtEnd(element);
		}
		
		newNode.next = prevNode.next;
		prevNode.next.previous = newNode;
		newNode.previous = prevNode;
		prevNode.next = newNode;
		
		
		
		
	}

	@Override
	public void deleteAtBegining() {
		
		if(head.next ==null)
		{
			head=tail=null;
			System.out.println("Linked List is Empty");
		}
		else
		{
			
			head = head.next;
			head.previous = null;
		}	
				
	}

	@Override
	public void deleteAtEnd() {
		
		if(tail == head)
		{
			tail=head=null;
			System.out.println("Linked List is Empty");
		}
		else
		{
			tail.previous.next = null;
			tail = tail.previous;
			
		}
		
	}

//	Need Check
	@Override
	public void deleteNode(Node node) {
		
//		System.out.println("-2");
//		current = head;
//		if(current == null || node == null)
//		{
//			System.out.println("List or Node is null");
//			return;
//		}
		
		if(head == node) {
		    head = head.next;
		    if (head != null) 
		    { 
		        head.previous = null;
		    }
		    return;
		}
		
		if(tail == node) {
		    Node temp = tail.previous;
		    temp.next = null; 
		    tail = temp;      
		    return;
		}
		

		if (node.previous != null) {
          
            node.previous.next = node.next;
        }
        
        if (node.next != null) {
            node.next.previous = node.previous;
        }
		
		
		
	}

	@Override
	public void deleteAtPosition(int position) {
		current = head;
		int count = 0;
		while(current != null)
		{
			if(count == position)
			{
				current.previous.next = current.next;
				current.next.previous = current.previous;
			}
			count++;
			current = current.next;
		}
		if(position>count)
			System.out.println("Element not exist as the position is out of bound");
		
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
	public void deleteAllOccurence(T data) {
		if(head == null )
		{
			System.out.println("List is Empty");
			return;
		}
		
		current = head;
		
		while(current!=null)
		{
			if(current.data == data)
			{
				System.out.println("called");
				deleteNode(current);
			}
			
			current = current.next;
		}
	
			
	}
	public void reversePrint()
	{
		if(head == null || tail == null)
		{
			System.out.println("List is Empty");
		}
		current = tail;
		while(current !=  null)
		{
			System.out.print(current.data+ " ");
			current = current.previous;
		}
		
	}
	
	

}
