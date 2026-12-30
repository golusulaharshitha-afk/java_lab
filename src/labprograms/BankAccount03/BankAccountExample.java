package labprograms.BankAccount03;

class BankAccount{
    private String accountHolder;
    private  double balance;
    //constructer
    BankAccount(String name, double balance){
        this.accountHolder = name;
        if (balance >= 0){
            this.balance = balance;
        }else{
            this.balance = 0;
        }
    }
    //getter for balance

    public double getBalance() {
        return balance;
    }
    //setter for balance

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }else{
            System.out.println("Balance cannot be negative");
        }
    }
    //display account deatils
    void display(){
        System.out.println("Account Holder:" + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b = new BankAccount("harshitha",5000);
        b.setBalance(3000);
        System.out.println("Test 1: " + b.getBalance());
        b.setBalance(-2000);
        System.out.println("Test 2: " + b.getBalance());
        b.setBalance(0);
        System.out.println("Test 3: " + b.getBalance());
        b.display();
    }

}
