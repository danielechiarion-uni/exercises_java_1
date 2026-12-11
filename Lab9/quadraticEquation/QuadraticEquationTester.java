import java.util.Scanner;
import java.util.InputMismatchException;

public class QuadraticEquationTester{
  public static void main(){
    /* create scanner objects
    and variables in order to get the values */
    Scanner scanner = new Scanner(System.in);
    double a, b, c;
    
    /* use try catch for scanner input */
    try{
      System.out.println("Inserisci coefficiente a: ");
      a = scanner.nextDouble();
      System.out.println("Inserisci coefficiente b: ");
      b = scanner.nextDouble();
      System.out.println("Inserisci coefficiente c: ");
      c = scanner.nextDouble();
    }catch(InputMismatchException e){
      System.out.println("Input double fornito non valido: "+e);
      scanner.close();
      return;
    }catch(IllegalStateException e){
      System.out.println(e);
      scanner.close();
      return;
    }
    
    /* create the quadratic equation and find the solutions */
    QuadraticEquation equation = new QuadraticEquation(a,b,c);
    try{
      System.out.println("Prima soluzione: "+equation.getSolution1());
      System.out.println("Seconda soluzione: "+equation.getSolution2());
    }catch(EquationSolutionException e){
      System.out.println(e);
    }
  }
}
