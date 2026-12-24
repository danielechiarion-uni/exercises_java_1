package interfaces;

/** 
	Interface to represent a set from the
	mathematical point of view. 
	Extends [Container]
*/
public interface Set extends Container{
	/**
		Method to understand if an object 
		is already inside the set
		@param object to check
		@return flag to indicate the presence of the object
	*/
	public abstract boolean contains(Object obj);
	/**
		Method to add an object inside the set. 
		Duplicates are simply dropped.
	*/
	public abstract void add(Object obj);
	/**
		Method to return a set expressed
		as an array
		@return array of objects 
	*/
	public abstract Object[] toArray();
}