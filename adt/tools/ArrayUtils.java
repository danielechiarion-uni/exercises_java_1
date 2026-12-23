package tools;

/**
	Class providing useful methods while using an array
*/
public class ArrayUtils {
	/**
		Static method to resize an array 
		doubling the initial dimension
		@param array initial array
		@return final array
	*/
	public static Object[] resize(Object[] array){
		Object[] newArray = new Object[array.length];
		System.arraycopy(array, 0, newArray, 0, array.length);
		return newArray;
	}
}