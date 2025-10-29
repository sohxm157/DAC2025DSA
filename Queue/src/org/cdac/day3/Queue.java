package org.cdac.day3;

public interface Queue  <T>{
	public void enqueue(T element);
	public T dequeue();
	public boolean isFull();
	public boolean isEmpty();
}
