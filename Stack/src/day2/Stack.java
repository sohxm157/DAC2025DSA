package day2;

public interface Stack<T> {
	
	public void push(T element);
	
	public T pop();
	
	public T peek();
	
	public boolean isEmpty();
	
	public boolean isFull();
	
	

}
