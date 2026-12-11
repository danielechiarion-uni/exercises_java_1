import java.util.Scanner;
import java.util.InputMismatchException;

public class SquareTest{
  public static void main(){
    /* declare objects for the comparison */
    Square square1 = new Square(0,0,0);
    Square square2 = new Square(0,0,0);
    
    /* input of the values */
    Scanner scanner = new Scanner(System.in);
    try{
      for(int i=0; i<2; i++){
        System.out.println("Inserisci la tripla di numeri");
        String[] input = scanner.nextLine().split(" ");
        int x = Integer.parseInt(input[0]);
        int y = Integer.parseInt(input[1]);
        int dimension = Integer.parseInt(input[2]);
        
        if(i==0){
          square1 = new Square(x, y, dimension);
        }else{
          square2 = new Square(x, y, dimension);
        }
      }
    }catch(InputMismatchException e){
      System.out.println(e);
      return;
    }catch(IllegalStateException e){
      System.out.println(e);
      return;
    }catch(Exception e){
      System.out.println(e);
    }
    
    /* print the two objects in order 
    the the area */
    int area1 = square1.getArea();
    int area2 = square2.getArea();
    if(area1 <= area2){
      System.out.println("Primo quadrato: [Quadrato1] con area " + area1);
      System.out.println("Secondo quadrato: [Quadrato2] con area " + area2);
    }else{
      System.out.println("Primo quadrato: [Quadrato2] con area " + area2);
      System.out.println("Secondo quadrato: [Quadrato1] con area " + area1);
    }
    
    /* input to resize the square */
    Scanner console = new Scanner(System.in);
    try{
      for(int i=0; i<2; i++){
        System.out.println("Inserisci la coppia di numeri: ");
        String[] input = console.nextLine().split(" ");
        int width = Integer.parseInt(input[0]);
        int height = Integer.parseInt(input[1]);
        
        if(i==0){
          square1.setSize(width, height);
        }else{
          square2.setSize(width, height);
        }
      }
      scanner.close();
    }catch(IllegalArgumentException e){
      System.out.println(e);
      scanner.close();
      return;
    }catch(Exception e){  
      System.out.println(e);
      scanner.close();
      return;
    }
    
    area1 = square1.getArea();
    area2 = square2.getArea();
    if(area1 <= area2){
      System.out.println("Primo quadrato: [Quadrato1] con area " + area1);
      System.out.println("Secondo quadrato: [Quadrato2] con area " + area2);
    }else{
      System.out.println("Primo quadrato: [Quadrato2] con area " + area2);
      System.out.println("Secondo quadrato: [Quadrato1] con area " + area1);
    }
  }
}
