package interfaces;

/**
	Interface extending [Container] 
	to handle table functions using
	an integer key for better computational performance.
*/
public interface Table extends Container{
	/**
		Method to insert a new pair inside the table. 
		If a value has already been inserted, replace it.
		@param key must be integer
		@param value
	*/
	public abstract void insert(int key, Object value);
	/**
		Method to remove a certain pair using the key
		@param key must be integer
		@param value
		@return object just removed, NULL otherwise
	*/
	public abstract Object remove(int key);	
	/**
		Method to find a certain object using the key
		@param key must be integer
		@param value 
		@return object just found, null otherwise
	*/
	public abstract Object find(int key);
}