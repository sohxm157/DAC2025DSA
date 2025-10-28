package day2;

public class FixedStackSize implements Stack<String> {
	
	private String[] s;
	private int top;
	
	FixedStackSize(int size)
	{
		s = new String[size];
		top = -1;
	}

	@Override
	public void push(String element) {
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
	public String pop() {
		
		try {
			if(isEmpty())
				throw new StackUnderFlowException("Stack is empty");
			String popElement = s[top];
			top = top-1;
			return popElement;
		}
		catch(StackUnderFlowException e)
		{
			e.printStackTrace();
		}
		return "";
		
	}
	
	@Override
	public String peek()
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
