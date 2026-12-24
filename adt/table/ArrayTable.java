package table;

import interfaces.Table;
import exceptions.InvalidTablePositionException;

/**
	Function to handle a fixed size array map
	implementing all the functions described by the interface
*/
public class ArrayTable implements Table{
	/* define attributes */
	protected Object[] array;
	
	/**
		Constructor of the fixed size array map
		@param size fixed-size of the map
	*/
	public ArrayTable(int size)throws IllegalArgumentException{
		if(size<=0){
			throw new IllegalArgumentException("Invalid size of the map");
		}
	}
	
	@Override
	public boolean isEmpty(){
		/* search between all the elements. 
		at the first not null value return true */
		for(int i=0; i<this.array.length;i++){
			if(this.array[i] != null){
				return false;
			}
		}
		
		return true;
	}
	
	@Override
	public void makeEmpty(){
		for(int i=0; i<this.array.length;i++){
			this.array[i] = null;
		}
	}
	
	@Override
	public void insert(int key, Object value)throws InvalidTablePositionException{
		if(key<0 || key>=this.array.length){
			throw new InvalidTablePositionException();
		}
		
		this.array[key] = value;
	}
	
	@Override
	public Object find(int key)throws InvalidTablePositionException{
		if(key<0 || key>=this.array.length){
			throw new InvalidTablePositionException();
		}
		
		return this.array[key];
	}
	
	@Override
	public Object remove(int key)throws InvalidTablePositionException{
		Object obj = this.find(key); // get the object
		this.array[key] = null; // put the element to null
		
		return obj;
	}
} 