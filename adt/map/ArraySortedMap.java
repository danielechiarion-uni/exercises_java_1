package map;

import interfaces.SortedMap;
import tools.Pair;
import tools.ArrayUtils;

/**
	Class implementing a map with data 
	always sorted to improve perfomance during 
	research and remove.
*/
public class ArraySortedMap implements SortedMap{
	/* instance attributes */
	protected Pair[] array;
	protected int size;
	
	/* defining constants */
	/**
		Constant declaring the default size 
		for the array
	*/
	protected static int DEFAULTSIZE = 10;
	
	/**
		Constructor to instantiate a new array
		with the default size.
	*/
	public ArraySortedMap(){
		this.size = 0;
		this.array = new Pair[DEFAULTSIZE];
	}
	
	@Override
	public boolean isEmpty(){
		return this.size == 0;
	}
	
	@Override
	public void makeEmpty(){
		this.size = 0;
	}
	
	/* NOT SUPPORTED METHODS
	accepting objects */
	@Override
	public void put(Object key, Object value){
		throw new UnsupportedOperationException();
	}
	@Override
	public Object get(Object key){
		throw new UnsupportedOperationException();
	}
	@Override
	public Object remove(Object key){
		throw new UnsupportedOperationException();
	}
	
	/* method to understand if a pair 
	is inside the array with the same key */
	protected int indexOf(Object key){
		/* declare index for the binary search */
		int start = 0, end = this.size -1;
		
		while(start<end){
			int mid = (start + end) / 2;
			if(((Comparable)this.array[mid].key).compareTo(key)==0){
				return mid;
			}
			else if(((Comparable)this.array[mid].key).compareTo(key)<0){
				start = mid;
			}
			else{
				end = mid;
			}
		}
		
		return -1;
	}
	
	/* OVERLOAD METHODS  */
	public void put(Comparable key, Object value){
		int index = this.indexOf(key);
		/* if the index is valid replace the value, 
		otherwise add a new pair, handling resize */
		if(index>=0){
			this.array[index].value = value;
		}else{
			if(this.size == this.array.length){
				this.array = (Pair[])ArrayUtils.resize(this.array);
			}
			
			index = this.size; 
			while(index > 0 && ((Comparable)this.array[index-1].key).compareTo(key)>0){
				this.array[index] = this.array[index-1];
				index--;
			}
			this.array[index] = new Pair(key, value);
			this.size++;
		}
	}
	
	public Object get(Comparable key){
		/* ask for the index first, 
		then decide whether to return the value or null */
		int index = this.indexOf(key);
		if(index>=0)
			return this.array[index].value;
		else	
			return null;
	}
	
	public Object remove(Comparable key){
		/* ask for the index first, 
		then decide whether to return the value or null */
		int index = this.indexOf(key);
		
		if(index<0)
			return null;
		
		Object obj = this.array[index].value;
		/* shift all the elements to the left */
		for(int i=this.size-1;i>index;i--){
			this.array[i-1]=this.array[i];
		}
		return obj;
	}
	
	@Override
	public Comparable[] sortedKeys(){
		Comparable[] keys = new Comparable[this.size]; // create the list
		
		for(int i=0; i<keys.length;i++){
			keys[i] = (Comparable)this.array[i].key;
		}
		
		return keys;
	}
	
	@Override
	public Object[] keys(){
		return this.sortedKeys();
	}
}