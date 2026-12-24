package set;

import interfaces.SortedSet;
import tools.ArrayUtils;

/**
	Class implementing a costantly sorted set 
	in order to be more efficient during elements
	addition and research
*/
public class ArraySortedSet implements SortedSet{
	/* define attributes */
	protected int size;
	protected Comparable[] array;
	
	/* define constants */
	protected static final int DEFAULTSIZE = 10;
	
	/**
		Constructor for the array set,
		defining a first array with the size counter.
	*/
	public ArraySortedSet(){
		this.size = 0;
		this.array = new Comparable[DEFAULTSIZE];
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
	public boolean contains(Comparable obj){
		/* declare the indexes to use
		for the binary search */
		int start = 0, end = this.size;
		
		while(start<end){
			int mid = (start + end) / 2;
			if(obj.compareTo(this.array[mid])==0){
				return true;
			}else if(obj.compareTo(this.array[mid])<0){
				end = mid;
			}else{
				start = mid;
			}
		}
		
		return false;
	}
	
	@Override
	public void add(Comparable obj){
		/* first control if the object already 
		exists, otherwise don't do anything */
		if(this.contains(obj)) return;
		
		/* then control if the array is full. 
		In that case, resize it */
		if(this.size == this.array.length){
			this.array = (Comparable[])ArrayUtils.resize(this.array);
		}
		
		/* apply insertion sort in order 
		keep the set always sorted */
		int index = this.size;
		while(index>0 && obj.compareTo(this.array[index-1])<0){
			this.array[index] = this.array[index-1];
			index--;
		}
		this.array[index] = obj; // place the object inside the position found
	}
	
	@Override
	public Comparable[] toSortedArray(){
		Comparable[] output = new Comparable[this.size];
		System.arraycopy(this.array, 0, output, 0, this.size);
		return output;
	}
	
	@Override
	public Object[] toArray(){
		return this.toSortedArray();
	}
	
	/**
		Static method to execute subtraction between two sets
		@param s1 first set where to subtract
		@param s2 second set which subtracts
		@return the resulting set from this operation
	*/
	public static ArraySortedSet subtraction(ArraySortedSet s1, ArraySortedSet s2){
		/* create a new set */
		ArraySortedSet output = new ArraySortedSet();
		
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
	public static ArraySortedSet intersection(ArraySortedSet s1, ArraySortedSet s2){
		/* create the new set */
		ArraySortedSet output = new ArraySortedSet();
		
		/* pick up the set where to analyze all the objects.
		it's better to choose the set with less elements. */
		ArraySortedSet set, other;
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
	public static ArraySortedSet union(ArraySortedSet s1, ArraySortedSet s2){
		ArraySortedSet output = new ArraySortedSet();
		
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
	
	/* *** NOT IMPLEMENTED METHODS *** */
	@Override
	public void add(Object obj){
		throw new UnsupportedOperationException();
	}
	@Override
	public boolean contains(Object obj){
		throw new UnsupportedOperationException();
	}
}