package stack;

import exceptions.EmptyStackException;
import tools.ArrayUtils;

/** 
	Class implementing stack with growing dimension
	extending [FixedArrayStack] class
*/
public class GrowingArrayStack extends FixedArrayStack{
	/**
		Constructor for the stuck using the 
		default size
	*/
	public GrowingArrayStack(){
		super();
	}
	
	@Override
	public void push(Object obj){
		/* implementing the resize method this time */
		if(this.array.length == this.size){
			this.array = ArrayUtils.resize(this.array);
		}
		
		super.push(obj); // call the super method for the rest
	}
}