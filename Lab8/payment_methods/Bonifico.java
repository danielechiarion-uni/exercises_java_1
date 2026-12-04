public class Bonifico extends MetodoDiPagamento{
  /* create private attributes 
  for the bonifico */
  private String iban;
  private String causale;
  
  /* constructor method passing 
  parameters for both class and superclass */
  public Bonifico(double importo, String valuta, String iban, String causale){
    super(importo, valuta);
    this.iban = iban;
    this.causale = causale;
  }
  
  @Override
  public void elaboraPagamento(){
    System.out.println("Disposizione bonifico SEPA verso IBAN: "+this.iban);
    System.out.println("Causale: "+this.causale+" (Accredito previsto in 1-2 giorni lavorativi)...");
  }
}
