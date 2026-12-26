package interfaces;

import java.util.NoSuchElementException;

/**
	Define interface for list iterator 
	which allows the developer to
	access to the elements inside the linked list and 
	do actions without violating the incapsulation
*/
public interface ListIterator{
	/**
		Method expressing whether the iterator
		can access to the same element or not.
		@return boolean flag
	*/
	public abstract boolean hasNext();
	/**
		Method to get the next element from the linked list
		@return next element
		@throws NoSuchElementException if the element does not exists
	*/
	public abstract Object next() throws NoSuchElementException;
	/**
		Method to add object to the current position 
		of the iterator
		@param x object to add
	*/
	public abstract void add(Object x);
	/**
		Method to remove object in the current position
		of the iterator
		@throws IllegalStateException if the method has been invoked more than once
	*/
	public abstract void remove() throws IllegalStateException;
}