package org.cdac.doublylinkedlist;



import org.cdac.linkedlist.LinkedList;
import org.cdac.linkedlist.Node;

public class Entry {
	public static void main(String[] args) {
		
		LinkedList<Integer> list = new DoublyLinkedList<>();
		list.insertAtBegining(5);
		list.insertAtBegining(35);
		list.insertAtBegining(5);
		list.insertAtBegining(15);
		list.insertAtBegining(35);
//		list.insertAtBegining(15);
//		list.insertAtBegining(15);
//		list.insertAtBegining(25);
		
//		list.insertAtEnd(15);
		
		list.display();
		
		list.deleteAllOccurence(5);
		
//		list.deleteAtPosition(6);
//		list.deleteAtEnd();
//		list.deleteAtEnd();
//		list.deleteAtBegining();
//		list.deleteAtBegining();
//		list.deleteAtBegining();
		
		
		
		list.display();
		list.reversePrint();
//		list.display();
		
		
	}
	
	
	
}
