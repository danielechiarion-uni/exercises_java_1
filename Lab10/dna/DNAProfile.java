import java.util.Scanner;
import java.io.*;

public class DNAProfile{
  public static void main(String[] args){
    /* control the numbers of arguments,
    otherwise return an illegal argument exception */
    if(args.length != 2){
      System.out.println("Numero di argomenti non valido. Ne sono richiesti 2");
      return;
    }
    
    /* create the first file reader to read the existing profiles */
    FileReader reader = null;
    try{
      reader = new FileReader(args[0]);
    }catch(FileNotFoundException e){
      System.out.println(e);
      return;
    }
    String[] strList = readSTRs(reader); // read the STRs inside the file
    DNASubject[] subjects;
    try{
      subjects = readSubjects(reader); // read the subjects
    }catch(IOException e){
      System.out.println(e);
    }
  }
  
  public static String[] readSTRs(FileReader reader){
    Scanner scanner = new Scanner(reader); // use the scanner
    String[] columns = scanner.nextLine().split(" "); // find the first line
    scanner.close();
    
    /* the first column is the field 'name', 
    ignore it and copy the name of all the other STRs */
    String[] strList = new String[columns.length-1];
    System.arraycopy(columns, 1, strList, 0, strList.length);
    return strList;
  }
  
  public static DNASubject[] readSubjects (FileReader reader) throws IOException{
    String content;
    try{
       content = reader.readAllAsString();
    }catch(IOException e){
      throw new IOException(e);
    }
    
    String[] rows = content.split("\n"); // spli the rows
    DNASubject[] subjects = new DNASubject[rows.length-1]; // the first row is the heading
    for(int i=1;i<rows.length;i++){
      String[] columns = rows[i].split(" "); // split the columns
      int[] strOccurrences = new int[columns.length-1]; // the first one is for the name
      for(int j=1; j<columns.length; j++){
        strOccurrences[j-1] = Integer.parseInt(columns[j]); // copy the str occurrences
      }
      
      subjects[i] = new DNASubject(columns[0], strOccurrences); // add the dna subject to the list
    }
    
    return subjects;
  }
}
