import java.util.Scanner;

public class TestInterruttore{
  public static void main(){
    /* create the two switches and 
    return the current status, also with the bulb */
    Interruttore switch1 = new Interruttore();
    Interruttore switch2 = new Interruttore();
    printCurrentStatus(new Interruttore[] {switch1, switch2});
    
    /* instantiate scanner and choice
    variable */
    Scanner scanner = new Scanner(System.in);
    int choice = -1;
    while(choice!=0){
      System.out.println("Scegli l'interruttore 1 e 2 (0 per uscire):");
      choice = scanner.nextInt();
      
      if(choice<1 || choice>2) continue;
      
      /* understand which switch I have to 
      interact with and print the new status */
      if(choice == 1){
        switch1.changeStatus();
      }else{
        switch2.changeStatus();
      }
      printCurrentStatus(new Interruttore[] {switch1, switch2});
    }
    
    scanner.close();
  }
  
  public static void printCurrentStatus(Interruttore[] switches){
    for(int i=0; i<switches.length;i++){
      System.out.println("Interruttore "+(i+1)+": "+switches[i].printStatus());
    }
    
    if(Interruttore.isBulbOn()){
      System.out.println("Lampadina accesa");
    }else{
      System.out.println("Lampadina spenta");
    }
  }
}
