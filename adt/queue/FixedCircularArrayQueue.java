package queue;

import interfaces.Queue;
import exceptions.EmptyQueueException;
import exceptions.FullQueueException;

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
		return this.front == this.back;
	}
	
	@Override
	public void makeEmpty(){
		this.front = 0;
		this.back = 0;
	}
	
	/* method to understand if 
	the array is full */
	protected boolean isFull(){
		/* when the front index is under the back index
		they can occupy a maximum of length-1 position. 
		when front == back it means the array is empty. */
		if(this.front<this.back && this.back-this.front == this.array.length-1){
			return true;
		}
		/* if the back is under the front index the logic is similar, 
		but, in this case, the difference of position has to be 1 */
		else if(this.back < this.front && this.front-this.back==1){
			return true;
		}
		
		return false;
	}
	
	/* method to increase correctly the index
	using the circular logic */
	protected int increaseIndex(int index){
		return ++index % this.array.length;
	}
	
	@Override
	public void enqueue(Object obj)throws FullQueueException{
		/* throw an exception when the queue is full */
		if(this.isFull()){
			throw new FullQueueException();
		}
		
		this.array[this.back] = obj; 
		this.back = this.increaseIndex(this.back); // update the index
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
		this.front = this.increaseIndex(this.front); // then update the index
		return obj; // return the object
	}
}