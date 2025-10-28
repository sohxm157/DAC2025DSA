package org.cdac.singlylinkedlist;

import org.cdac.linkedlist.LinkedList;
import org.cdac.linkedlist.Node;

public class Entry {
	
	public static void main(String[] args) {
		
		LinkedList<Integer> singlelist = new SinglyLinkedList<>();
//		
		singlelist.insertAtBegining(5);
		singlelist.insertAtBegining(55);
		singlelist.insertAtEnd(60);
		singlelist.insertAtEnd(70);
		singlelist.insertAtBegining(55);
		singlelist.insertAtBegining(45);
		singlelist.insertAtBegining(55);
		singlelist.insertAtBegining(55);
		
		singlelist.display();
		
		singlelist.deleteAllOccurence(70);
		

		
//		singlelist.deleteAtEnd();
//		singlelist.deleteAtEnd();
//		singlelist.deleteAtEnd();
//		singlelist.deleteAtEnd();
		
//		singlelist.deleteAtBegining();
//		singlelist.deleteAtBegining();
//		singlelist.deleteAtBegining();

		
		singlelist.display();
		
		
		
	}
	
}
