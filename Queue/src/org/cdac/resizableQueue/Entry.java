package org.cdac.resizableQueue;

public class Entry {
	public static void main(String[] args) {
		ResizableSizeQueue obj = new ResizableSizeQueue();
		
		obj.enqueue(2);
		obj.enqueue(5);
		obj.enqueue(7);
		obj.enqueue(9);
		obj.enqueue(11);
		obj.enqueue(13);
		obj.enqueue(15);
		obj.enqueue(17);
		obj.enqueue(15);
		obj.enqueue(17);
		obj.enqueue(15);
		obj.enqueue(17);
		obj.enqueue(15);
		obj.enqueue(17);
		obj.enqueue(15);
		obj.enqueue(17);
		
		
		
		System.out.println(obj.dequeue());
		System.out.println(obj.dequeue());
		System.out.println(obj.dequeue());
		System.out.println(obj.dequeue());
		System.out.println(obj.dequeue());
		System.out.println(obj.dequeue());
		
	}
}
