package linkedList;

import java.util.NoSuchElementException;

import interfaces.Container;
import interfaces.ListIterator;
import exceptions.EmptyLinkedListException;
import tools.ListNode;

/**
	Class implementing [Container] which represents a 
	Concrete Data Structure to replace the array in order
	to realize the different ADTs.
*/
public class LinkedList implements Container{
	/* attributes definition */
	protected ListNode head;
	protected ListNode tail;
	
	/**
		Constructor of the linked list
		putting head and tail to a void list node reference,
		at the beginning.
	*/
	public LinkedList() {
		this.head = this.tail = new ListNode();
	}
	
	@Override
	public boolean isEmpty(){
		return this.head == this.tail; // return true if head and tail have the same null reference
	}
	
	@Override
	public void makeEmpty(){
		this.head = this.tail = new ListNode();
	}
	
	/**
		Method getting the first element of the list node
		@return first object found
		@throws EmptyLinkedListException if the linked list is empty
	*/
	public Object getFirst() throws EmptyLinkedListException{
		/* control if the linked list is empty, 
		in that case throw an exception */
		if(this.isEmpty()){
			throw new EmptyLinkedListException();
		}
		
		return this.head.getNext().getElement(); // the head has the element set to null, so we have to find the next one
	}
	
	/**
		Method getting the last element of the list node
		@return last object found
		@throws EmptyLinkedListException if the linked list is empty
	*/
	public Object getLast() throws EmptyLinkedListException{
		/* control if the linked list is empty, 
		in that case throw an exception */
		if(this.isEmpty()){
			throw new EmptyLinkedListException();
		}
		
		return this.tail.getElement();
	}
	
	/**
		Function to add an element at the beginning
		of a linked list
		@param e object to add
	*/
	public void	addFirst(Object e){
		/* create the new node with content
		the new object and next the reference inside the head */
		ListNode n = new ListNode(e, this.head.getNext());
		this.head.setNext(n); // set the new next references
		
		/* if the linked list was empty before, 
		which means the next reference of the node is null, 
		assign to the tail the new list node created */
		if(n.getNext() == null){
			this.tail = n;
		}
	}
	
	/**
		Function to add an element at the end of the linked list
		@param e object to add
	*/
	public void addLast(Object e){
		ListNode n = new ListNode(e, null); // ad the last element with null reference
		this.tail.setNext(n); // set next reference to the tail
		this.tail = n; // assign at the end the new list node to the tail
	}
	
	/**
		Function to remove the element at the beginning of the linked list
		@return object just removed
		@throws EmptyLinkedListException if the linked list is empty
	*/
	public Object removeFirst()throws EmptyLinkedListException{
		/* control if the linked list is empty, 
		in that case throw an exception */
		if(this.isEmpty()){
			throw new EmptyLinkedListException();
		}
		
		Object returnObject = this.head.getNext().getElement(); // the the first element
		ListNode nextNode = this.head.getNext().getNext(); // get the second reference
		this.head.setNext(nextNode); // set the next reference of the head with the second reference
		
		/* if the next node is null 
		equal the had to the tail */
		if(nextNode == null){
			this.makeEmpty();
		}
		
		return returnObject; // return object found
	}
	
	/**
		Function to remove the element at the end of the linked list
		@return object just removed
		@throws EmptyLinkedListException if the linked list is empty
	*/
	public Object removeLast()throws EmptyLinkedListException{
		/* control if the linked list is empty, 
		in that case throw an exception */
		if(this.isEmpty()){
			throw new EmptyLinkedListException();
		}
		
		ListNode node = this.head; 
		/* go at the end of the list before
		the tail */
		while(node.getNext() != this.tail){
			node = node.getNext();
		}
		Object returnObject = this.tail.getElement(); // get the object to return
		node.setNext(null); // set the next element to null
		this.tail = node; // assign the previous node to the tail
		
		return returnObject;
	}
	
	/**
		Method to get a new iterator to operate
		with the elements of the linked list without violating the incapsulation
		@return iterator of the linked list
	*/
	public ListIterator getIterator(){
		return new LinkedListIterator(this.head);
	}
	
	/* *** PRIVATE CLASS *** */
	/* list iterator to handle operations with list nodes
	without violating incapsulation */
	private class LinkedListIterator implements ListIterator{
		/* define attributes */
		protected ListNode previous; // previous list node
		protected ListNode current; // current list node selected
		
		/* constructor accepting the first list node
		where to start the iterator operations */
		public LinkedListIterator(ListNode head){
			this.current = head;
			this.previous = null;
		}
		
		@Override
		public boolean hasNext(){
			return this.current.getNext() != null;
		}
		
		@Override
		public Object next() throws NoSuchElementException{
			if(!this.hasNext())
				throw new NoSuchElementException();
			
			this.previous = this.current; // set the previous to the current
			this.current = this.current.getNext(); // to the current assing the next
			return this.current.getElement();
		}
		
		@Override
		public void add(Object x){
			ListNode n = new ListNode(x, this.current.getNext()); // create the new node
			this.current.setNext(n); // set the next reference of the current node to the new node
			/* make the current node the previous one
			and the new node to current */
			this.previous = this.current;
			this.current = n;
			
			/* if we are at the end of the linked list
			assing the new node to the tail */
			if(this.current.getNext() == null){
				tail = this.current;
			}
		}
		
		@Override
		public void remove()throws IllegalStateException{
			/* if there is no previous reference before 
			throw an illegal state exception */
			if(this.previous == null){
				throw new IllegalStateException();
			}
			
			this.previous.setNext(this.current.getNext()); // skip the reference of the current object
			this.current = this.previous; // set the current node to the previous one
			this.previous = null; // delete the previous reference
			
			/* handle the tail problem */
			if(this.current.getNext() == null){
				tail = this.current;
			}
		}
	}
}