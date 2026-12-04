public class PayPal extends MetodoDiPagamento{
  /* creating private attribute 
  for payment method*/
  private String email;
 
  /* create constructor in order to 
  initialize the attributes */
  public PayPal(double importo, String valuta, String email){
    super(importo, valuta);
    this.email = email;
  }
  
  @Override
  public void elaboraPagamento(){
    System.out.println("Reindirizzamento a PayPal e addebito sull'account: "+this.email+" ..."); 
  }
}
