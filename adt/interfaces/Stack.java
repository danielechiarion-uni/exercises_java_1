package interfaces;

/**
	Public interface extending the [Container] interfaces
	in order to be used for different types of stacks
*/
public interface Stack extends Container{
	/**
		Method to push the element at the last position
		of the array
		@param obj object to be inserted
	*/
	public abstract void push(Object obj);
	/**
		Method to remove the latest element 
		pushed inside the stack
		@return object to be removed
	*/
	public abstract Object pop();
	/**
		Getter of the latest element pushed into the stack
		@return object to view
	*/
	public abstract Object top();
}