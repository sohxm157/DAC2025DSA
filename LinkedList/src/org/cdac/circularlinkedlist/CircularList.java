package org.cdac.circularlinkedlist;

import org.cdac.doublylinkedlist.DoublyLinkedList;
import org.cdac.linkedlist.LinkedList;
import org.cdac.linkedlist.Node;

public class CircularList<T> implements LinkedList<T> {
	
	Node dummy = new Node(null);
	Node tail ;
	Node head;
	Node current;
	
	public CircularList()
	{
		head.previous = dummy;
		tail.next = dummy;
		
		 dummy.next = head;
		 dummy.previous = tail;
		
	}
	
		
	@Override
	public void insertAtBegining(T element) {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.insertAtBegining(element);
		
	}

	@Override
	public void insertAtEnd(T element) {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.insertAtEnd(element);
		
	}
//	Require check
	@Override
	public void insertAfterNode(Node prevNode, T element) {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.insertAfterNode(prevNode, element);
		
	}

	@Override
	public void deleteAtBegining() {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.deleteAtBegining();
		
	}

	@Override
	public void deleteAtEnd() {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.deleteAtEnd();
		
	}

	@Override
	public void deleteNode(Node node) {
		
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.deleteNode(node);
		
	}

	@Override
	public void deleteAtPosition(int position) {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.deleteAtPosition(position);
		
	}

	@Override
	public void deleteAllOccurence(T data) {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.deleteAllOccurence(data);
		
	}

	@Override
	public void display() {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.display();
		
	}

	@Override
	public void reversePrint() {
		DoublyLinkedList<T> temp =  new DoublyLinkedList<T>();
		temp.reversePrint();
		
	}
	

}
