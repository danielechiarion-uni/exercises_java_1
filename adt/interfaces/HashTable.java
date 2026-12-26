package interfaces;

/**
	Interface describing methods for
	an hash table ADT, extending [Container]
*/
public interface HashTable extends Container{
	/**
		Function adding a new pair to the hash table. 
		If the key is already contained into the hash table, update the value.
		@param key
		@param value
	*/
	public abstract void add(Object key, Object value);
	/**
		Function removing an object using the key.
		If the key is not found, the function ends with a silent error.
		@param key
	*/
	public abstract void remove(Object key);
	/**
		Function to find an object using a key
		@param key
		@return object found, null otherwise
	*/
	public abstract Object find(Object key);
}