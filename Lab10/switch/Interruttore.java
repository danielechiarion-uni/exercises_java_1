public class Interruttore{
  /* declare status of the bulb, which is common to 
  every switch */
  private static boolean bulbStatus = false;

  /* define attributes of the switch */
  private boolean status;
  
  /* constructor for the switcher */
  public Interruttore(){
    this.status = status;
  }
  
  /* function to return the
  status of the switch */
  public boolean getStatusInterruttore(){
    return this.status;
  }
  
  /* method to return if the bulb is on */
  public static boolean isBulbOn(){
    return bulbStatus;
  }
  
  /* function to change the status
  of the bulb */
  public void changeStatus(){
    this.status = !this.status;
    bulbStatus = !bulbStatus;
  }
  
  /* method to return the status
  of the switch and the bulb using the string */
  public String printStatus(){
    if(this.status){
      return "up";
    }else{
      return "down";
    }
  }
}
