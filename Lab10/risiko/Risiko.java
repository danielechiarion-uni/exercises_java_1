import java.util.Scanner;

public class Risiko{
  public static void main(){
    /* ask for the name of the two players, 
    in order to create them */
    Scanner scanner = new Scanner(System.in);
    System.out.println("Inserisci il nome del primo giocatore ");
    String firstName = scanner.nextLine();
    System.out.println("Inserisci il nome del secondo giocatore ");
    String secondName = scanner.nextLine();
    scanner.close();
    
    Player player1 = new Player(firstName);
    Player player2 = new Player(secondName);
    
    /* throw the dices for player and 
    print the result */
    player1.turno();
    player2.turno();
    System.out.println(player1.toString());
    System.out.println(player2.toString());
    
    System.out.println(vincitore(player1, player2)); // decide and print the winner
  }
  
  /* method to sort the array of the dice 
  turn and compare them each other. 
  Return the winning player with the score */
  private static String vincitore(Player player1, Player player2){
    /* get the sort dice and 
    return it to standard output */
    int[] dice1 = player1.sortDice();
    int[] dice2 = player2.sortDice();
    System.out.println("Lanci ordinati");
    System.out.println(String.format("[%d,%d,%d]", dice1[0], dice1[1], dice1[2]) + " " + player1.getName());
    System.out.println(String.format("[%d,%d,%d]", dice2[0], dice2[1], dice2[2]) + " " + player2.getName());
    
    /* compare the dice turn each other
    and decide the winner */
    for(int i=0; i<dice1.length; i++){
      if(dice1[i]>dice2[i]){
        player1.addPoint();
      }else if(dice2[i]>dice1[i]){
        player2.addPoint();
      }else{
        player1.addPoint();
        player2.addPoint();
      }
    }
    
    /* the compare the final scores
    and return the string with the winner */
    String winner;
    int score1 = player1.getScore();
    int score2 = player2.getScore();
    if(score1 > score2){
      winner = player1.getName();
    }else{
      winner = player2.getName();
    }
    
    return String.format("Vince %s: %d-%d", winner, score1, score2);
  }
}
