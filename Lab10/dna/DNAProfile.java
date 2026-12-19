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
    System.out.println("Lettura STRs...ok");
    System.out.println(strList);
    DNASubject[] subjects = new DNASubject[0];
    try{
      reader = new FileReader(args[0]);
      subjects = readSubjects(reader); // read the subjects
      reader.close();
    }catch(IOException e){
      System.out.println(e);
    }
    System.out.println("Lettura soggetti...ok");
    printSubjects(subjects);
    
    /* read the dna string in order to count the STRs */
    String dnaString;
    try{
      reader = new FileReader(args[1]);
      dnaString = readDNAString(reader);
    }catch(IOException e){
      System.out.println(e);
      return;
    }
    System.out.println("Lettura stringa DNA...ok");
    System.out.println(dnaString);
    
    DNASubject criminal = findSTRs(dnaString, strList); // analyze the criminal
    System.out.println("Profilazione criminale...ok - " + criminal.toString());
    String nameResult = findCriminal(criminal, subjects);
    System.out.println("Controllo corrispondenze...ok");
    
    /* then print the result */
    if(nameResult == null)
      System.out.println("Nessuna corrispondenza trovata");
    else
      System.out.println("1 corrispondenza trovata: "+nameResult);
  }
  
  private static String[] readSTRs(FileReader reader){
    Scanner scanner = new Scanner(reader); // use the scanner
    String[] columns = scanner.nextLine().split(" "); // find the first line
    
    /* the first column is the field 'name', 
    ignore it and copy the name of all the other STRs */
    String[] strList = new String[columns.length-1];
    System.arraycopy(columns, 1, strList, 0, strList.length);
    return strList;
  }
  
  private static DNASubject[] readSubjects (FileReader reader) throws IOException{
    String content;
    try{
       content = reader.readAllAsString();
    }catch(IOException e){
      throw new IOException(e);
    }finally{
      reader.close();
    }
    
    String[] rows = content.split("\n"); // spli the rows
    DNASubject[] subjects = new DNASubject[rows.length-1]; // the first row is the heading
    for(int i=1;i<rows.length;i++){
      String[] columns = rows[i].split(" "); // split the columns
      int[] strOccurrences = new int[columns.length-1]; // the first one is for the name
      for(int j=1; j<columns.length; j++){
        strOccurrences[j-1] = Integer.parseInt(columns[j]); // copy the str occurrences
      }
      
      subjects[i-1] = new DNASubject(columns[0], strOccurrences); // add the dna subject to the list
    }
    
    return subjects;
  }
  
  private static String readDNAString(FileReader reader) throws IOException{
    String content;
    try{
       content = reader.readAllAsString();
    }catch(IOException e){
      throw new IOException(e);
    }finally{
      reader.close();
    }
    return content.trim();
  }
  
  private static DNASubject findSTRs(String dnaString, String[] strs){
    /* create an array with the same length 
    of the strs found */
    int[] strOccurrences = new int[strs.length];
    /* then for each strs find how many occurrences
    there are in the string */
    for(int i=0; i<strs.length; i++){
      strs[i] = strs[i].trim();
      int counter = 0;
      for(int j=0;j<=dnaString.length()-strs[i].length();j++){
        /* compare the substring with the str and
        understand if they are equals. 
        In this case increment the occurrences */
        String compareString = dnaString.substring(j, strs[i].length() + j); 
        if(compareString.equalsIgnoreCase(strs[i])){
          counter++;
          j+=strs[i].length()-1; // if a match has been found move right after this substring
        }
      }
      strOccurrences[i] = counter; // match the str with the counter
    }
    return new DNASubject("Criminal", strOccurrences); // return the DNA subject
  }
  
  private static String findCriminal(DNASubject criminal, DNASubject[] subjects){
    /* cycle all the subjects and find
    the perfect matching, otherwise return null*/
    /* We assume that there is only one corresponding result, 
    and not more. */
    for(DNASubject currentSubject : subjects){
      if(currentSubject.matches(criminal)){
        return currentSubject.getName();
      }
    }
    
    return null;
  }
  
  private static void printSubjects(DNASubject[] subjects){
    for(DNASubject subject : subjects){
      System.out.println(subject.toString());
    }
  }
} 
