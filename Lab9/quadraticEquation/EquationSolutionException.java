class EquationSolutionException extends RuntimeException{
  private String message;

  public EquationSolutionException(String message){
    this.message = message;
  }
  
  @Override
  public String toString(){
    return String.format("[EquationSolutioneException] %s", this.message);
  }
}
