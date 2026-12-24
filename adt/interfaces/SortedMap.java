package interfaces;

/**
	Interface describing a map with sorted pairs
	extending the [Map] interface.
*/
public interface SortedMap extends Map{
	/**
		Method getting sorted keys 
		from the map. 
		@return array of sorted keys.
	*/
	public Comparable[] sortedKeys();
}