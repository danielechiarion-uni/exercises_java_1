package interfaces;

/**
	Interface describing the associative ADT
	called as map, handling key and value relations
*/
public interface Map extends Container{
	/**
		Method putting a new pair of key and value
		inside the map. If a same key has been entered before \
		the new value overrides the old one.
		@param keys
		@param value
	*/
	public abstract void put(Object key, Object value);
	/**
		Method to get a value inside the map 
		searching with the key
		@param key
		@return value found, NULL otherwise
	*/
	public abstract Object get(Object key);
	/**
		Method to remove a pair using its key
		@param key 
		@return value found, NULL otherwise
	*/
	public abstract Object remove(Object key);
	/**
		Method to get all the keys of the map 
		as an array. 
		@return array of keys
	*/
	public abstract Object[] keys(); 
}