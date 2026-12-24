package interfaces;

/**
	Interface to describe methods of a double-handed queue, 
	interacting both with the front and back part of the queue
*/
public interface Deque extends Container{
	/**
		Method to add the object at the beginning 
		of the queue. 
		@param obj object to add
	*/
	public abstract void addFirst(Object obj);
	/**
		Method to add an object at the end 
		of the queue
		@param obj object to add
	*/
	public abstract void addLast(Object obj);
	/**
		Method to remove the object at the beginning 
		of the queue
		@return object just removed
	*/
	public abstract Object removeFirst();
	/**
		Method to remove the object at the end
		of the queue
		@return object just removed
	*/
	public abstract Object removeLast();
	/**
		Getter of the object at the beginning of the queue
		@return first object
	*/
	public abstract Object getFirst();
	/**
		Getter of the object at the end of the queue
		@return last object
	*/
	public abstract Object getLast();
}