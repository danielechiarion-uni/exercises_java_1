package interfaces;

/**
	Basic interface used for every kind of ADT
*/
public interface Container{
	/**
		Method returning if the ADT is empty
		@return flag of the result
	*/
	public abstract boolean isEmpty();
	/**
		Method to make empty an ADT 
	*/
	public abstract void makeEmpty();
}