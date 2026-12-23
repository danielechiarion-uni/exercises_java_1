package stack;

import interfaces.Stack;
import exceptions.EmptyStackException;
import exceptions.FullStackException;

/** 
	Class managing a stack with an initial fixed size
*/
public class FixedArrayStack implements Stack{
	/* declare static values */
	/**
		Constant to express the default size of the 
		array when nothing is given in input
	*/
	public static int ARRAYDEFAULTSIZE = 10;
	
	/* attributes definition */
	protected int size;
	protected Object[] array;
	
	/**
		Constructor for the fixed array stack
		creating an array with the default size of the class.
		@throws IllegalArgumentException when the default size is not valid
	*/
	public FixedArrayStack()throws IllegalArgumentException{
		this(ARRAYDEFAULTSIZE);
	}
	
	/**
		Overload constructor of the fixed array stack
		with an initial size expressed
		@param initialSize initial size of the array
		@throws IllegalArgumentException when the initial size is not valid
	*/
	public FixedArrayStack(int initialSize)throws IllegalArgumentException{
		if(initialSize <= 0){
			throw new IllegalArgumentException("Initial size given not valid");
		}
		
		this.size = 0;
		this.array = new Object[initialSize];
	}
	
	@Override
	public boolean isEmpty(){
		return this.size == 0;
	}
	
	@Override
	public void makeEmpty(){
		this.size = 0;
	}
	
	@Override
	public void push(Object obj) throws FullStackException{
		/* control if the size is correct,
		otherwise throw a full stack exception */
		if(this.array.length == this.size){
			throw new FullStackException();
		}
		
		/* add the new element and
		update the size counter */
		this.array[this.size++] = obj;
	}
	
	@Override
	public Object top() throws EmptyStackException{
		/* if the size is empty 
		return the exception */
		if(this.size==0){
			throw new EmptyStackException();
		}
		
		return this.array[this.size-1];
	}
	
	@Override
	public Object pop() throws EmptyStackException{
		Object obj = this.top(); // first call the top method
		this.size--; // then update the size
		
		return obj;
	}
}