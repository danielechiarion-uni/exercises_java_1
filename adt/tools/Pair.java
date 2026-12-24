package tools;

/**
	Instance using key and value to 
	adopt on associative ADTs
*/
public class Pair{
	/* define attributes */
	public Object key;
	public Object value;
	
	/**
		Constructor of a pair
		@param key
		@param value
	*/
	public Pair(Object key, Object value){
		this.key = key;
		this.value = value;
	}
	
	@Override
	public boolean equals(Object other){
		if(!(other instanceof Pair)) return false; // control the object type
		
		Pair otherPair = (Pair)other; // convert the object to a pair
		/* compare type and value of 
		the key */
		return otherPair.key.getClass() == this.key.getClass() && otherPair.key.equals(this.key);
	}
}