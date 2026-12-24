package queue;

import exceptions.EmptyQueueException;
import tools.ArrayUtils;

/**
	Class representing an array queue using circular index system
	with the possibility to resize and grow its dimension
*/
public class GrowingCircularArrayQueue extends FixedCircularArrayQueue{
	/**
		Constructor method using the default size
		defined inside the superclass
	*/
	public GrowingCircularArrayQueue(){
		super();
	}
	
	@Override
	public void enqueue(Object obj){
		/* when the array is full resize it */
		if(this.isFull()){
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
		
		super.enqueue(obj); // call the super method then
	}
}