package set;

import interfaces.Set;
import tools.ArrayUtils;

/**
	Class implementing a set of generic
	and not sorted values. 
*/
public class ArraySet implements Set{
	/* define attributes */
	protected int size;
	protected Object[] array;
	
	/* define constants */
	protected static final int DEFAULTSIZE = 10;
	
	/**
		Constructor for the array set,
		defining a first array with the size counter.
	*/
	public ArraySet(){
		this.size = 0;
		this.array = new Object[DEFAULTSIZE];
	}
	
	@Override
	public boolean isEmpty(){
		return this.size == 0;
	}
	
	@Override
	public void makeEmpty(){
		this.size = 0;
	}
	
	@Override
	public boolean contains(Object obj){
		/* look inside all the arrays and find
		if an element is equal to another. 
		At the first match return the value */
		for(int i=0;i<this.size;i++){
			if(this.array[i].equals(obj)){
				return true;
			}
		}
		
		return false;
	}
	
	@Override
	public void add(Object obj){
		/* first control if the object already 
		exists, otherwise don't do anything */
		if(this.contains(obj)) return;
		
		/* then control if the array is full. 
		In that case, resize it */
		if(this.size == this.array.length){
			this.array = ArrayUtils.resize(this.array);
		}
		
		/* then add finally the element */
		this.array[this.size++] = obj;
	}
	
	@Override
	public Object[] toArray(){
		Object[] output = new Object[this.size];
		System.arraycopy(this.array, 0, output, 0, this.size);
		return output;
	}
	
	/**
		Static method to execute subtraction between two sets
		@param s1 first set where to subtract
		@param s2 second set which subtracts
		@return the resulting set from this operation
	*/
	public static ArraySet subtraction(ArraySet s1, ArraySet s2){
		/* create a new set */
		ArraySet output = new ArraySet();
		
		/* cycle between all the elements 
		of the first one and see if the elements are also in second set. 
		Otherwise add them to the new set */
		for(int i=0; i<s1.size;i++){
			if(!s2.contains(s1.array[i])){
				output.add(s1.array[i]);
			}
		}
		
		return output;
	}
	
	/**
		Static method to execute the intersection between to sets
		@param s1 first set
		@param s2 second set
		@return the resulting set from this operation
	*/
	public static ArraySet intersection(ArraySet s1, ArraySet s2){
		/* create the new set */
		ArraySet output = new ArraySet();
		
		/* pick up the set where to analyze all the objects.
		it's better to choose the set with less elements. */
		ArraySet set, other;
		if(s1.size < s2.size){
			set = s1;
			other = s2;
		}else{
			set = s2;
			other = s1;
		}
		
		/* then cycle look inside all the elements
		in the set and accept only the ones contained both in
		the first and the second set */
		for(int i=0; i<set.size;i++){
			if(other.contains(set.array[i])){
				output.add(s1.array[i]);
			}
		}
		
		return output;
	}
	
	/**
		Static method to execute the union between two sets
		@param s1 first set
		@param s2 second set
		@return resulting set from this operation
	*/
	public static ArraySet union(ArraySet s1, ArraySet s2){
		ArraySet output = new ArraySet();
		
		/* first add all the elements in the first array. 
		I can't just assing the s1 to the output because it would 
		not create a copy */
		for(int i=0; i<s1.size;i++){
			output.add(s1.array[i]);
		}
		for(int i=0; i<s2.size;i++){
			output.add(s2.array[i]);
		}
		
		return output;
	}
}