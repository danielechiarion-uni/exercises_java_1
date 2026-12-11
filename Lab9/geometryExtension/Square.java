import java.awt.Rectangle;

class Square extends Rectangle{
  public Square(int x, int y, int side){
    super(x, y, side, side); // invoke the constructor of the rectangle
  }
  
  /* new method to calculate the area */
  public int getArea(){
    return (int)Math.pow(super.getWidth(), 2);
  }
  
  /* override method to resize the square using
  both width and height */
  @Override
  public void setSize(int width, int height) throws IllegalArgumentException{
    if(width != height){
      throw new IllegalArgumentException("[Square] setSize() method must have 'width' and 'height' the same");
    }
    
    super.setSize(width, height);
  }
  
  /* function to set the size 
  using only one dimension */
  public void setSize(int dim){
    super.setSize(dim, dim);
  }
}
