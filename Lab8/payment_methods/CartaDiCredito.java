public class CartaDiCredito extends MetodoDiPagamento{
  /* define new attributes 
  for the credit card */
  private String numeroCarta;
  private String titolare;
  
  /* constructor accepting attributes 
  for both class and superclass */
  public CartaDiCredito(double importo, String valuta, String numeroCarta, String titolare){
    super(importo, valuta);
    this.numeroCarta = numeroCarta;
    this.titolare = titolare;
  }
  
  @Override
  public void elaboraPagamento(){
    String cardProtectedNumber = "**** " + this.numeroCarta.substring(this.numeroCarta.length()-4);
    System.out.println("Elaborazione pagamento con Carta di Credito ("+cardProtectedNumber+" di "+this.titolare+" ...)");
  }
}
