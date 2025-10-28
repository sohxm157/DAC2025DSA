package day2.resizableArray;

class StackOverFlowException extends Exception
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2809179689910516006L;

	public StackOverFlowException(String message)
	{
		super(message);
	}

}

class StackUnderFlowException extends Exception 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 4715473122818581045L;

	public StackUnderFlowException(String message)
	{
		super(message);
	}
}
