public class QuadraticEquation
{
  /* create private attributes */
  private double acoeff;
  private double bcoeff;
  private double ccoeff;
  private double delta;
   
  /*
      Costruttore: riceve i coefficienti a, b, c dell'equazione quadratica
      e inizializza i campi di esemplare secondo i valori ricevuti
  */
  public QuadraticEquation(double acoeff, double bcoeff, double ccoeff)
  {
	  this.acoeff = acoeff;
    this.bcoeff = bcoeff;
    this.ccoeff = ccoeff;
  }



  /*
      Restituisce la prima delle due soluzioni dell'equazione quadratica,
      usando la ben nota formula...
  */
  public double getSolution1() throws EquationSolutionException
  {
    /* first check if the solution is invalid */
	  if(!this.hasSolutions()){
	    throw new EquationSolutionException("Quadratic equation has no solution!");
	  }
	  
	  /* calculate the first solution */
	  return (Math.sqrt(this.delta) - this.bcoeff) / (this.acoeff*2);
  }


  /*
      Restituisce la seconda delle due soluzioni dell'equazione quadratica,
      usando la ben nota formula...
  */
  public double getSolution2() throws EquationSolutionException
  {
	  /* first check if the solution is invalid */
	  if(!this.hasSolutions()){
	    throw new EquationSolutionException("Quadratic equation has no solution!");
	  }
	  
	  /* calculate the first solution */
	  return (-Math.sqrt(this.delta) - this.bcoeff) / (this.acoeff*2);
  }


  /*
      Restituisce il valore false se l'equazione non ha soluzioni
      (ovvero se il discriminante e` negativo)
  */
  public boolean hasSolutions() throws EquationSolutionException
  {
    /* before calculating delta
    understand if the equation has infinite solutions */
    if(this.acoeff==0 && this.bcoeff==0 && this.ccoeff==0){
      throw new EquationSolutionException("Quadratic equation has infinite solutions!");
    }
    
	  this.delta = Math.pow(this.bcoeff,2) - 4*this.acoeff*this.ccoeff;
	  if(this.delta < 0)
	    return false;
	    
	  return true;
  }
}
