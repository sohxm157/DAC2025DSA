package day2.reverseArray;

public class FixedStackSize implements Stack<Integer> {
	
	private Integer[] s;
	private int top;
	
	FixedStackSize(int size)
	{
		s = new Integer[size];
		top = -1;
	}
	
	

	@Override
	public void push(Integer element) {
		try
		{
			if(isFull())
				throw new StackOverFlowException("Stack is full ");
			
			top = top+1;
			s[top]=element;
		}
		catch(StackOverFlowException e)
		{
			e.printStackTrace();
		}
		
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
		if(top==-1)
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
