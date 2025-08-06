public class BankAccount {
    int AccountId;
    String holderName;
    double balance;

    BankAccount(int AccountId,String holderName,double balance){
        this.AccountId=AccountId;
        this.balance=balance;
        this.holderName=holderName;
    }
    public int getAccountId() {
        return AccountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getHolderName() {
        return holderName;
    }
    void deposit(double amount) throws NegativeAmountException{
        balance+=amount;
        if (amount<=0){
            throw new NegativeAmountException("0'dan küçük değer giremezsiniz.");
        }
    }
   void withdraw(double amount) throws InsufficientFundsException, NegativeAmountException{
        if (amount>=balance){
            throw new InsufficientFundsException("Insufficient founds.");
        }if (amount<=0){
            throw new NegativeAmountException("0'dan küçük değer giremezsiniz.");
       }
   }
    void transfer(BankAccount target, double amount) throws InsufficientFundsException,
            NegativeAmountException, NullPointerException{
        this.withdraw(amount);
        target.deposit(amount);
        if (target==null){
            throw new NullPointerException();
        }
        if (amount<=0){
            throw new NegativeAmountException("Less than 0");
        }
        if (amount>=balance){
            throw new InsufficientFundsException("Insufficient Funds.");
        }
    }

    @Override
    public String toString() {

        String st="";
        st+="\nId:\n"+ getAccountId() + "\nHolder Name:\n" + getHolderName()+ "\nCurrent Balance:\n"+getBalance();
        return st;
    }
}
