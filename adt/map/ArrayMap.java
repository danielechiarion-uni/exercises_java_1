package map;

import interfaces.Map;
import tools.Pair;
import tools.ArrayUtils;

/**
	Class implementing Map to manage
	all the functions provided by the interface
*/
public class ArrayMap implements Map{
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
	public ArrayMap(){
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
	
	/* method to understand if a pair 
	is inside the array with the same key */
	protected int indexOf(Object key){
		for(int i=0; i<this.size;i++){
			if(key.equals(this.array[i].key)){
				return i;
			}
		}
		return -1;
	}
	
	@Override
	public void put(Object key, Object value){
		int index = this.indexOf(key);
		/* if the index is valid replace the value, 
		otherwise add a new pair, handling resize */
		if(index>=0){
			this.array[index].value = value;
		}else{
			if(this.size == this.array.length){
				this.array = (Pair[])ArrayUtils.resize(this.array);
			}
			this.array[this.size++] = new Pair(key, value);
		}
	}
	
	@Override
	public Object get(Object key){
		/* ask for the index first, 
		then decide whether to return the value or null */
		int index = this.indexOf(key);
		if(index>=0)
			return this.array[index].value;
		else	
			return null;
	}
	
	@Override
	public Object remove(Object key){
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
	public Object[] keys(){
		Object[] keyList = new Object[this.size];
		for(int i=0;i<this.size;i++){
			keyList[i] = this.array[i].key;
		}
		return keyList;
	}
}