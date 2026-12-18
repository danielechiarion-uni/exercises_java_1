import java.util.Random;

/**
  Class to handle player actions during
  Risiko game
*/
public class Player{
  /* define private attributes to be used */
  private String name;
  private int[] diceTurn;
  private int score;
  
  /* define private static objects 
  to be used inside the class */
  private static Random random = new Random();
  
  /**
    Public constructor of the Player class receiving the name
    to create the instance
    @param aName name of the player
  */
  public Player(String aName){
    this.name = aName;
    this.diceTurn = new int[3];
    this.score = 0;
  }
  
  /**
    Getter of the name
    @return name of the player
  */
  public String getName() {return this.name;}
  
  /** 
    Getter of the score
    @return score of the player
  */
  public int getScore() {return this.score;}
  
  /**
    Public method extracted randomly 
    the values for the dice
  */
  public void turno(){
    for(int i=0; i<this.diceTurn.length;i++){
      this.diceTurn[i] = random.nextInt(1,7);
    }
  }
  
  /**
    Function returning a copy of the original
    dice array sorted
    @return sorted array or the dice thrown
  */
  public int[] sortDice(){
    int[] arrayCopy = new int[this.diceTurn.length]; // create new array
    
    for(int i=0; i<arrayCopy.length;i++){
      if(i==0){
        arrayCopy[i] = this.diceTurn[i];
      }else {
        /* if the new value is not on first position,
        try a sort of merge sort moving the sorted values
        to the other array */
        int j=i;
        while(j>0 && arrayCopy[j-1]>this.diceTurn[i]){
          arrayCopy[j] = arrayCopy[j-1];
          j--;
        }
        arrayCopy[j] = this.diceTurn[i];
      }
    }
    
    return arrayCopy;
  }
  
  /** 
    Method to add a point to the current score
  */
  public void addPoint(){
    this.score++;
  }
  
  /**
    Method to reset the score of the player
  */
  public void resetScore(){
    this.score = 0;
  }
  
  /**
    Method return the string format to represent the player
    @return formatted string with name of the player and dice thrown
  */
  @Override
  public String toString(){
    return String.format("Lanci di %s: [%d,%d,%d]", this.name, this.diceTurn[0], this.diceTurn[1], this.diceTurn[2]);
  }
} 
