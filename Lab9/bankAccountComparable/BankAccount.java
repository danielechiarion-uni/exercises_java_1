public class BankAccount implements Comparable<BankAccount>
{
    public BankAccount()
    {
        balance = 0;
    }

    public BankAccount(double initialBalance)
    {   
        deposit(initialBalance);
    }

    public void deposit(double amount)
    {
        if (amount <= 0)
            throw new IllegalArgumentException();
        balance = balance + amount;
    }

    public void withdraw(double amount)
    {
        if (amount > balance || amount <= 0)
            throw new IllegalArgumentException();
        balance = balance - amount;
    }

    public void transfer(double amount, BankAccount other)
    { 
        withdraw(amount);
        other.deposit(amount);
    }


    // ------- metodi di accesso --------

    public double getBalance()
    {   
        return balance;
    }


    // ------ metodi di Object da sovrascrivere ---------
    // ......... toString e equals ......................
    @Override
    public String toString(){
      return String.format("BankAccount[balance = %.2f]", this.balance);
    }
    @Override
    public boolean equals(Object other){
      if(!(other instanceof BankAccount)){
        return false;
      }
      BankAccount otherAccount = (BankAccount)other;
      return this.balance == otherAccount.balance;
    }
    
    /* define override of compare to in
    order to compare different bank account */
    @Override
    public int compareTo(BankAccount other){
      if(this.balance<other.balance){
        return -1;
      }else if(this.balance == other.balance){
        return 0;
      }else{
        return 1;
      }
    }

    // -------- campi di esemplare ---------

    private double balance;
}

