package org.cdac.day3;

public class FixedSizeQueue implements Queue<Integer> {
	
	int front;
	int rear;
	int[] arr;
	
	FixedSizeQueue(int size){
		arr=new int[size];
		front= 0;
		rear=0;
	}
	
	
	
	@Override
	public void enqueue(Integer element) {
		try
		{
			if(isFull())
				throw new QueueIsFullException("No more space left");
			front=(front+1)%arr.length;
			arr[front]=element;
		}
		catch(QueueIsFullException e) {
			e.printStackTrace();
		}
		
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
