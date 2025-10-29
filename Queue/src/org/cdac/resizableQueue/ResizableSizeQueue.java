package org.cdac.resizableQueue;

import org.cdac.day3.Queue;

public class ResizableSizeQueue implements Queue<Integer> {
	
	int front;
	int rear;
	int[] arr;
	
	
	
	public  ResizableSizeQueue()
	{
		arr = new int  [10];
	}
	
	public int[] resize(int[] s) 
	{
		int [] resizedArray = new int [s.length *2];
		
		for(int i = 0; i< s.length ; i++)
		{
			resizedArray[i]=s[i];
		}
		return resizedArray;
	}
	
	@Override
	public void enqueue(Integer element) {
		
			if(isFull())
				arr = resize(arr);
				
			front=(front+1)%arr.length;
			arr[front]=element;
		
		
	}

	@Override
	public Integer dequeue() {
		try
		{
			if(isEmpty())
				throw new QueueIsEmptyException("No elements present");
		
			rear =(rear+1)%arr.length;
			int deletedElement = arr[rear];
			return deletedElement;
		}
		catch(QueueIsEmptyException e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public boolean isFull() {
		if(front == arr.length-1)
			return true;
		return false;
	}

	@Override
	public boolean isEmpty() {
		if(rear == front)
			return true;
		return false;
	}
	

}
