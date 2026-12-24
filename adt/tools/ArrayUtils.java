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
	
	/**
		Static method to understand if a circular array is empty
		@param front index at the beginning of the array
		@param back index at the end of the array
	*/
	public static boolean isCircularEmpty(int front, int back){
		return front == back;
	}
	
	/**
		Static method to understand if a circular array is full
		@param array array where to execute the control
		@param front index at the beginning of the array
		@param back index at the back of the array
		@return boolean flag to indicate whether the array is full or not
	*/
	public static boolean isCircularFull(Object[] array, int front, int back){
		/* when the front index is under the back index
		they can occupy a maximum of length-1 position. 
		when front == back it means the array is empty. */
		if(front<back && back-front == array.length-1){
			return true;
		}
		/* if the back is under the front index the logic is similar, 
		but, in this case, the difference of position has to be 1 */
		else if(back < front && front-back==1){
			return true;
		}
		
		return false;
	}
	
	/**
		Static method to increase index inside a circular array
		@param index index to increase
		@param array array where the index belongs
		@return updated index
	*/
	public static int circularIncreaseIndex(int index, Object[] array){
		return ++index % array.length;	
	}
	
	/**
		Static method to decrase index inside a circular array
		@param index index to decrease
		@param array array where the index belongs
		@return updated index
	*/
	public static int circularDecreaseIndex(int index, Object[] array){
		if(index - 1 < 0){
			return array.length-1;
		}
		return index--;
	}
}