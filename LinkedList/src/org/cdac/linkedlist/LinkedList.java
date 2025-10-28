package org.cdac.linkedlist;




public interface LinkedList<T> {
	public void insertAtBegining(T element);
	public void insertAtEnd(T element);
	public void insertAfterNode( Node prevNode,T element);
	
	public void deleteAtBegining();
	public void deleteAtEnd();
	public void deleteNode(Node node);
	public void deleteAtPosition(int position);
	void deleteAllOccurence(T data);
	
	public void display();
	public void reversePrint();
	
}
