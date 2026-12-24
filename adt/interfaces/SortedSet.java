package interfaces;

/**
	Interface extending [Set] in order 
	to operate with comparable elements and 
	keep a set costantly sorted.
*/
public interface SortedSet extends Set{
	/** 
		Method to control whether an element is inside
		the set and is comparable, so it is possible to use the 
		binary search. 
		@param obj object to search
		@return flag to indicate the presence of the object
	*/
	public abstract boolean contains(Comparable obj);
	/**
		Method adding a new object to the
		set keeping them in order using insertion sort
		@param obj object to be added
	*/
	public abstract void add(Comparable obj);
	/**
		Method returning an array with the elements
		of the set sorted and instance of Comparable
		@return array of the set
	*/
	public abstract Comparable[] toSortedArray();
}