package queue;

import interfaces.Queue;
import exceptions.EmptyQueueException;
import exceptions.FullQueueException;
import tools.ArrayUtils;

/**
	Class implementing fixed-size queue using
	circular array system for indexes
*/
public class FixedCircularArrayQueue implements Queue{
	/* define instance attrributes */
	protected int front;
	protected int back;
	protected Object[] array;
	
	/* define constants to
	use inside the class */
	/** Static constant in order to define
	the default size to be used */
	public static final int DEFAULTSIZE = 10;
	
	/** 
		Constructor of the queue receving the initial size to use
		@param initialSize initial size of the array
		@throws IllegalArgumentException when the initial size is not valid
	*/
	public FixedCircularArrayQueue(int initialSize)throws IllegalArgumentException{
		/* control if the initial size is 
		a valid integer */
		if(initialSize < 0){
			throw new IllegalArgumentException("Initial size not valid");
		}
		
		this.front = 0;
		this.back = 0;
		this.array = new Object[initialSize];
	}
	
	/**
		Overload constructor using as size the default size
		@throws IllegalArgumentException when the default size is not valid
	*/
	public FixedCircularArrayQueue()throws IllegalArgumentException{
		this(DEFAULTSIZE); // call the other method
	}
	
	@Override
	public boolean isEmpty(){
		return ArrayUtils.isCircularEmpty(this.front, this.back); // call the static method
	}
	
	@Override
	public void makeEmpty(){
		this.front = 0;
		this.back = 0;
	}
	
	/* function to understand if the
	queue is full */
	protected boolean isFull(){
		return ArrayUtils.isCircularFull(this.array, this.front, this.back);
	}
	
	@Override
	public void enqueue(Object obj)throws FullQueueException{
		/* throw an exception when the queue is full */
		if(this.isFull()){
			throw new FullQueueException();
		}
		
		this.array[this.back] = obj; 
		this.back = ArrayUtils.circularIncreaseIndex(this.back, this.array); // update the index
	}
	
	@Override
	public Object getFront()throws EmptyQueueException{
		/* understand if the queue is empty,
		then return the object */
		if(this.isEmpty()){
			throw new EmptyQueueException();
		}
		
		return this.array[this.front];
	}
	
	@Override
	public Object dequeue()throws EmptyQueueException{
		Object obj = this.getFront(); // first call the method to return the object
		this.front = ArrayUtils.circularIncreaseIndex(this.back, this.array); // then update the index
		return obj; // return the object
	}
}