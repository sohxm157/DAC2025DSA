package day2.resizableArray;

import day2.reverseArray.Stack;

public class ResizableArray implements Stack<Integer> {
	
	int size = 3  ;
	int [] s ;
	int top ; 
	
	public  ResizableArray()
	{
		s = new int  [size];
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
	public void push(Integer element) {
		
			if(isFull())
				s=resize(s);
			
			top = top+1;
			s[top]=element;
		
		
		
	}

	@Override
	public Integer pop() {
		
		try {
			if(isEmpty())
				throw new StackUnderFlowException("Stack is empty");
			Integer popElement = s[top];
			top = top-1;
			return popElement;
		}
		catch(StackUnderFlowException e)
		{
			e.printStackTrace();
		}
		return 0;
		
	}
	
	@Override
	public Integer peek()
	{
		return s[top];
	}

	@Override
	public boolean isEmpty() {
		if(top==0)
			return true;
		return false;
	}

	@Override
	public boolean isFull() {
		if(top == s.length-1)
			return true;
		return false;
	}

}
