public class DNASubject{
  /* define private attributes */
  private String name;
  private int[] strOccurrences;
  
  /* create the constructor for the DNA Subject */
  public DNASubject(String name, int[] strOccurrences){
    this.name = name;
    this.strOccurrences = strOccurrences;
  }
  
  /* getter of the name */
  public String getName(){
    return this.name;
  }
  
  /* create method when a profile matches the other */
  public boolean matches(DNASubject other){
    for(int i=0; i<this.strOccurrences.length;i++){
      if(this.strOccurrences[i] != other.strOccurrences[i]){
        return false;
      }
    }
    
    return true;
  }
  
  @Override
  public String toString(){
    String output = name + " - ";
    for(int number : this.strOccurrences){
      output += number + " ";
    }
    return output;
  }
}
