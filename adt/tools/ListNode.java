package tools;

/**
	Class used to handle nodes inside 
	a linked list, with useful methods
	to interact with them.
*/
public class ListNode{
	/* define attributes */
	protected Object element;
	protected ListNode next;
	
	/**
		Constructor of the list node accepting the attributes
		to create a linked list node. Both values can be null.
		@param element object saved inside the node
		@param next reference to the next list node
	*/
	public ListNode(Object element, ListNode next){
		this.element = element;
		this.next = next;
	}
	
	/**
		Overload constructor giving all the attributes
		a null value
	*/
	public ListNode(){
		this.element = null;
		this.next = null;
	}
	
	/**
		Getter of element
		@return element of the list node
	*/
	public Object getElement() { return this.element; }
	/**
		Getter of the reference to the next node
		@return reference to the next list node
	*/
	public ListNode getNext() { return this.next; } 
	/**
		Setter of the element
		@param element new element to set (also null)
	*/
	public void setElement(Object element) { this.element = element; }
	/**
		Setter of the reference to the next node
		@param new reference to set (also null)
	*/
	public void setNext(ListNode next) { this.next = next; } 
}