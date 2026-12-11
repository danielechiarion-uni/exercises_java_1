public class ArrayAlgorithms{
  /* method to implement selection sort */
  public static void selectionSort(Comparable[] array){
    Comparable temp;
    for(int i=0; i<array.length-1;i++){
      int index = i;
      for(int j=i+1; j<array.length; j++){
        if(array[j].compareTo(array[index])<0){
          index = j;
        }
      }
      
      /* replace the object 
      with the minimum one */
      if(index != i){
        temp = array[i];
        array[i] = array[index];
        array[index] = temp;
      }
    }
  }
  
  /* method implementing insertion sort to sort an array */
  public static void insertionSort(Comparable[] array){
    for(int i=1; i<array.length;i++){
      int j=i;
      Comparable compareValue = array[i];
      while(j>0 && compareValue.compareTo(array[j-1])<0){
        array[j] = array[j-1];
        j--;
      }
      array[j] = compareValue;
    }
  }
  
  /* method implementing merge sort to sort an array */
  public static void mergeSort(Comparable[] array){
    /* return immediately the exit case */
    if(array.length<=1){
      return;
    }
    
    /* otherwise divide the array 
    into array left and array right and 
    then repeat the merge sort again */
    int midIndex = array.length/2;
    Comparable[] left = new Comparable[midIndex];
    Comparable[] right = new Comparable[array.length-midIndex];
    
    System.arraycopy(array, 0, left, 0, midIndex);
    System.arraycopy(array, midIndex, right, 0, array.length-midIndex);
    
    mergeSort(left);
    mergeSort(right);
    
    /* then merge array left and right when possible */
    merge(array, left, right);
  }
  
  private static void merge(Comparable[] array, Comparable[] left, Comparable[] right){
    /* declare indexes for the array */
    int index = 0, indexLeft = 0, indexRight = 0;
    
    while(indexLeft<left.length && indexRight<right.length){
      if(left[indexLeft].compareTo(right[indexRight])<=0){
        array[index++] = left[indexLeft++];
      }else{
        array[index++] = right[indexRight++];
      }
    }
    
    /* copy last remaining elements */
    while(indexLeft < left.length){
      array[index++] = left[indexLeft++];
    }
    while(indexRight < right.length){
      array[index++] = right[indexRight++];
    }
  }
  
  /* method for linear search */
  public static int linearSearch(Object[] array, Object element){
    for(int i=0; i<array.length; i++){
      if(array[i].equals(element)){
        return i;
      }
    }
    
    return -1;
  }
  
  /* method for binary search */
  public static int binarySearch(Comparable[] array, Comparable element){
    selectionSort(array); // first sort the array
    
    /* declare indexes where to do the research */
    int startIndex = 0, endIndex = array.length, midIndex = (startIndex+endIndex)/2;
    
    while(startIndex<=midIndex){
      if(array[midIndex].compareTo(element) == 0){
        return midIndex;
      }else if(array[midIndex].compareTo(element) < 0){
        startIndex = midIndex;
      }else{
        endIndex = midIndex;
      }
      midIndex = (startIndex+endIndex) / 2; // recover mid index
    }
    
    return -1;
  }
}
