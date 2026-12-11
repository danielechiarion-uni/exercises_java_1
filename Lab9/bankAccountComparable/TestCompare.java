import java.util.Random;

public class TestCompare{
  public static void main(){
    /* create an array of 10 
    bank accounts */
    BankAccount[] accounts = new BankAccount[10];
    
    /* populate the array with the values */
    Random random = new Random();
    for(int i=0; i<accounts.length;i++){
     accounts[i] = new BankAccount(random.nextInt(1,1000));
    }
    
    /* print the values of the array */
    System.out.println("Conti bancari creati: ");
    for(BankAccount account : accounts){
      System.out.println(account);
    }
    
    /* copy the original array to make each operation */
    BankAccount[] accountCopy = new BankAccount[accounts.length];
    
    /* selection sort */
    System.arraycopy(accounts, 0, accountCopy, 0, accounts.length);
    ArrayAlgorithms.selectionSort(accountCopy);
    System.out.println("\nArray ordinato con selection sort: ");
    for(BankAccount account : accountCopy){
      System.out.println(account);
    }
    
    /* insertion sort */
    System.arraycopy(accounts, 0, accountCopy, 0, accounts.length);
    ArrayAlgorithms.insertionSort(accountCopy);
    System.out.println("\nArray ordinato con insertion sort: ");
    for(BankAccount account : accountCopy){
      System.out.println(account);
    }
    
    /* merge sort */
    System.arraycopy(accounts, 0, accountCopy, 0, accounts.length);
    ArrayAlgorithms.mergeSort(accountCopy);
    System.out.println("\nArray ordinato con merge sort: ");
    for(BankAccount account : accountCopy){
      System.out.println(account);
    }
  }
}
