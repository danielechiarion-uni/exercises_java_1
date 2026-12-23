package interfaces;

/**
	Interface used for queue ADT
	extending the methods already provided by [Container]
*/
public interface Queue extends Container{
	/**
		Method which is expected to put the object at the 
		end of the array
		@param obj object to be enqueued
	*/
	public abstract void enqueue(Object obj);
	/**
		Method removing the element at first place
		@return object just removed
	*/
	public abstract Object dequeue();
	/** 
		Method to get the first element of the queue
		without removing it
	*/
	public abstract Object getFront();
}