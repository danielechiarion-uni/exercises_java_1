package queue;

import interfaces.Queue;
import exceptions.EmptyQueueException;
import exceptions.FullQueueException;

/**
	Class managing a fixed-size and 
	slow perfomance queue, shifting elements
	when removing them.
 */
public class SlowFixedArrayQueue implements Queue{
	/* definining attributes 
	for the array queue */
	protected int size;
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
	public SlowFixedArrayQueue(int initialSize)throws IllegalArgumentException{
		/* control if the initial size is 
		a valid integer */
		if(initialSize < 0){
			throw new IllegalArgumentException("Initial size not valid");
		}
		
		this.size = 0;
		this.array = new Object[initialSize];
	}
	
	/**
		Overload constructor using as size the default size
		@throws IllegalArgumentException when the default size is not valid
	*/
	public SlowFixedArrayQueue()throws IllegalArgumentException{
		this(DEFAULTSIZE); // call the other method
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
	public void enqueue(Object obj)throws FullQueueException{
		/* control if the array is 
		full before adding the object */
		if(this.size == this.array.length){
			throw new FullQueueException();
		}
		
		this.array[this.size++] = obj;
	}
	
	@Override
	public Object getFront()throws EmptyQueueException{
		/* first control if the queue is empty,
		as not to have an error not managed */
		if(this.isEmpty()){
			throw new EmptyQueueException();
		}
		
		return this.array[0];
	}
	
	@Override
	public Object dequeue()throws EmptyQueueException{
		Object obj = this.getFront(); // try collecting the object
		
		/* shift all the other elements on one step
		to the left in order to have a new element at the top */
		for(int i=1; i<this.size; i++){
			this.array[i-1] = this.array[i];
		}
		this.size--; // decrease the index
		
		return obj; // return the object
	}
}