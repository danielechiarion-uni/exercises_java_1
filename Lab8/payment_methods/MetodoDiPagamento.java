public abstract class MetodoDiPagamento{
  /* define protected attributes to be accessible
  from the subclasses */
  protected double importo;
  protected String valuta;
  
  public MetodoDiPagamento(double importo, String valuta){
    this.valuta = valuta;
    this.setImporto(importo);
  }
  
  /* create setter for the amount throwing
  an illegal argument exception if not valid */
  protected void setImporto(double importo) throws IllegalArgumentException{
    if(importo < 0.0){
      throw new IllegalArgumentException("'importo' attribute must be positive");
    }
    this.importo = importo;
  }
  
  /* create methods for the class */
  public abstract void elaboraPagamento();
  
  public void stampaRicevuta(){
    System.out.println("Ricevuta generata: operazione di "+this.importo+this.valuta+" registrata");
  }
}
