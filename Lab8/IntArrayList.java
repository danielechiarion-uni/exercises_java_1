public class IntArrayList{
  /* define static constants for the 
  creation of the array */
  private static final int INITIAL_SIZE = 10;
  
  /* define private attributes for the instance */
  private int[] v;
  private int vSize;
  
  /* define constructor assigning 
  default size to the array */  
  public IntArrayList(){
    this.v = new int[INITIAL_SIZE];
    this.vSize = 0;
  }
  
  /* resize the array using a x2 factor */
  public void resize(){
    int[] newV = new int[this.v.length*2];
    System.arraycopy(this.v, 0, newV, 0, this.v.length);
    v = newV; // assign the reference of the new array to the old one, to increase its size
  }
  
  /* function to get the element 
  at the specified index */
  public int get(int index) throws IllegalArgumentException{
    if(index >= 0 && index < this.vSize){
      return this.v[index];
    }
    throw new IllegalArgumentException("Indice nel metodo get() non valido");
  }
  
  /* method to return the actual size
  of the array */
  public int size(){
    return this.vSize; // just return the attribute
  }
  
  /* function to add a new element adjusting 
  the size automatically */
  public void add(int element){
    this.add(this.vSize, element); // call the method using as a position the last one
  }
  
  /* function returning a flag 
  if the element is inside the array */
  public boolean contains(int element){
    /* it is necessary to cycle just
    among the actually occupied places of the array */
    for(int i=0; i<this.vSize;i++){
      if(this.v[i] == element){
        return true;
      }
    }
    
    return false;
  }
  
  /* returns the list in a
  recognizable format */
  @Override
  public String toString(){
    String output = "[";
    for(int i=0;i<this.vSize;i++){
      output += this.v[i];
      if(i != this.vSize-1){
        output += ",";
      }
    }
    output += "]";
    return output;
  }
  
  /* function to add an element in a specific position */
  public void add(int position, int element) throws IllegalArgumentException{
    /* first control if the index is valid */
    if(position < 0 || position > this.vSize)
      throw new IllegalArgumentException("Posizione fornita nel metodo add() non valida");
    
    /* if the array is full
    resize it */
    if(this.vSize == this.v.length){
      this.resize();
    }
    
    /* then move the numbers from the 
    position selected to the end one place to the right */
    for(int i=this.vSize-1;i>=position;i--){
      this.v[i+1] = this.v[i];
    }
    
    /* then add the element in the position selected */
    this.v[position] = element;
    this.vSize++;
  }
  
  /* function to remove the element 
  in a specified position */
  public void remove(int position) throws IllegalArgumentException{
    /* first control if the index is valid */
    if(position < 0 || position > this.vSize)
      throw new IllegalArgumentException("Posizione fornita nel metodo remove() non valida");
    
    /* find all the element to the right of the number 
    and move it one place to the left */
    for(int i=position+1; i<this.vSize;i++){
      this.v[i-1] = this.v[i];
    }
    
    /* it remains one more value to be 
    eliminated. But, in this case, it is necessary 
    just to reduce the actual size of the array */
    this.vSize--;
  }
  
  /* function that makes the selection sort
  in order to sort the array */
  public void selectionSort(){
    for(int i=0; i<this.vSize-1;i++){
      int minPosition = i;
      for(int j=i+1; j<this.vSize;j++){
        if(this.v[j]<this.v[i]){
          minPosition = j;
        }
      }
      
      /* if another minPosition has been found, swap the values */
      if(minPosition!=i){
        int temp = this.v[i];
        this.v[i] = this.v[minPosition];
        this.v[minPosition] = temp;
      }
    }
  }
  
  /* function to order data inside the array 
  using the insertion sort */
  public void insertionSort(){
    for(int i=1; i<this.vSize;i++){
      int value = this.v[i];
      int index = i;
      while(index>0 && value<this.v[index-1]){
        this.v[index] = this.v[index-1];
        index--;
      }
      this.v[index] = value;
    }
  }
  
  /* array sort using merge sort */
  public void mergeSort(){
    mergeSortDivide(this.v, this.vSize);
  }
  
  private void mergeSortDivide(int[] array, int effectiveSize){
    /* checking real length of the array */
    if(effectiveSize<=1){
      return;
    }
    
    /* otherwise divide the array
    in two parts for the merge sort */
    int midIndex = effectiveSize / 2;
    int[] left = new int[midIndex];
    int[] right = new int[effectiveSize-midIndex];
    for(int i=0; i<midIndex;i++){
      left[i] = array[i];
    }
    for(int i=midIndex; i<effectiveSize;i++){
      right[i-midIndex] = array[i];
    }
    
    /* invoke the two merge sort methods
    for division */
    mergeSortDivide(left, left.length);
    mergeSortDivide(right, right.length);
    
    mergeSortMerge(array, left, right); // then sort the combination between left and right
  }
  
  private void mergeSortMerge(int[] array, int[] left, int[] right){
    /* create index for array, left and right */
    int index = 0, indexLeft = 0, indexRight = 0;
    
    while(indexLeft < left.length && indexRight < right.length){
      if(left[indexLeft]<=right[indexRight]){
        array[index++] = left[indexLeft++];
      }else{
        array[index++] = right[indexRight++];
      }
    }
    
    /* then put the last elements
    if something was missing */
    while(indexLeft<=left.length){
      array[index++] = left[indexLeft++];
    }
    while(indexRight<=right.length){
      array[index++] = right[indexRight++];
    }
  }
}
