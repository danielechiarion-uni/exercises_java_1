package deque;

import tools.ArrayUtils;

/** Class to manage double-endeed queue with growing size.
Subclass of [FixedArrayDeque] */
public class GrowingArrayDeque extends FixedArrayDeque{
	/**
		Constructor for the growing array deque
		using directly the default size
	*/
	public GrowingArrayDeque(){
		super();
	}
	
	@Override
	public void addFirst(Object obj){
		/* if the array is full, resize if first */
		if(this.isFull()){
			this.resize();
		}
		
		super.addFirst(obj); // then add the element
	}
	
	@Override
	public void addLast(Object obj){
		if(this.isFull()){
			this.resize();
		}
		
		super.addLast(obj);
	}
	
	/* method resizing the array before 
	adding a new element when the deque is full */
	protected void resize(){
		int previousSize = this.array.length; // memorize the previous size
		this.array = ArrayUtils.resize(this.array);
		/* if the back index was before the front index, 
		copy this part to the back in order to exploit the new space
		inside the queue in the correct way */
		if(this.back<this.front){
			for(int i=0; i<this.back;i++){
				this.array[i] = this.array[previousSize+i];
			}
			this.back += previousSize; // update the back index
		}
	}
}