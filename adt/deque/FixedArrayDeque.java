package deque;

import interfaces.Deque;
import exceptions.EmptyDequeException;
import exceptions.FullDequeException;
import tools.ArrayUtils;

/**
	Class implementing a fixed-array deque
	with the methods provided by the interface. 
	Using the circular array system directly.
*/
public class FixedArrayDeque implements Deque{
	/* declaring constants */
	/** Constant defining the default size
	of the array when not given as input */
	public static final int DEFAULTSIZE = 10;
	
	/* define instance attributes */
	protected int front;
	protected int back;
	protected Object[] array;
	
	/**
		Constructor of the fixed array queue 
		indicating the initial size to start
		@param initialSize size of the array
		@throws IllegalArgumentException if the size is not valid
	*/
	public FixedArrayDeque(int initialSize)throws IllegalArgumentException{
		/* control if the initial size is 
		a valid integer */
		if(initialSize < 0){
			throw new IllegalArgumentException("Initial size not valid");
		}
		
		this.array = new Object[initialSize];
		this.front = 0;
		this.back = 0;
	}
	
	/**
		Overload constructor using the default size
		in order to be built. 
	*/
	public FixedArrayDeque(){
		this(DEFAULTSIZE);
	}
	
	@Override
	public boolean isEmpty(){
		return ArrayUtils.isCircularEmpty(this.front, this.back);
	}
	
	@Override
	public void makeEmpty(){
		/* in this case start from the middle
		of the array, in order to avoid as much as possible
		front indexes which are bigger than back ones */
		this.front = this.array.length/2;
		this.back = this.front;
	}
	
	/* method to understand if 
	the array is full */
	protected boolean isFull(){
		return ArrayUtils.isCircularFull(this.array, this.front, this.back);
	}
	
	@Override
	public void addFirst(Object obj)throws FullDequeException{
		/* understand if the deque is full,
		in that case throw an exception */
		if(this.isFull()){
			throw new FullDequeException();
		}
		
		this.array[this.front] = obj; // add the object
		this.front = ArrayUtils.circularDecreaseIndex(this.front, this.array); // decrase the index
	}
	
	@Override
	public void addLast(Object obj)throws FullDequeException{
		/* understand if the deque is full,
		in that case throw an exception */
		if(this.isFull()){
			throw new FullDequeException();
		}
		
		this.array[this.back] = obj; // add the object
		this.back = ArrayUtils.circularIncreaseIndex(this.back, this.array); // decrase the index
	}
	
	@Override
	public Object getFirst()throws EmptyDequeException{
		if(this.isEmpty()){
			throw new EmptyDequeException();
		}
		
		return this.array[ArrayUtils.circularIncreaseIndex(this.front, this.array)];
	}
	
	@Override
	public Object getLast()throws EmptyDequeException{
		if(this.isEmpty()){
			throw new EmptyDequeException();
		}
		
		return this.array[ArrayUtils.circularDecreaseIndex(this.back, this.array)];
	}
	
	@Override
	public Object removeFirst()throws EmptyDequeException{
		Object obj = this.getFirst(); // get the object first
		this.front = ArrayUtils.circularIncreaseIndex(this.front, this.array); // update index
		return obj;
	}
	
	@Override
	public Object removeLast()throws EmptyDequeException{
		Object obj = this.getLast(); // get the object first
		this.back = ArrayUtils.circularDecreaseIndex(this.back, this.array); // update index
		return obj;
	}
}