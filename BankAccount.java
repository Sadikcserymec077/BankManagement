class BankAccount{
    private int accountNumber;
    private String accountHolderName;
    private int pin;
    private double balance;

    public BankAccount(int accountNumber,String accountHolderName,int pin,double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.pin=pin;
        this.balance=balance;
    }

    public boolean login(int enteredPin){
        if(pin == enteredPin)
        {
            System.out.println("Login successful!");
            return true;
        }
        else
        {
            System.out.println("Invalid Pin!");
            return false;
        }
    }
    public void checkBalance(){
        System.out.println("Balance : "+balance);
    }
    public void deposit(double amt){
        if(amt > 0)
        {
            balance += amt;
            System.out.println("Amount Deposited Successfully");
            System.out.println("Updated Balance: " + balance);
        }
        else
        {
            System.out.println("Invalid Deposit Amount");
        }
    }

    public void withdraw(double amount)
    {
        if(amount > 0 && amount <= balance)
        {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully");
            System.out.println("Updated Balance: " + balance);
        }
        else if(amount > balance)
        {
            System.out.println("InInsufficient Balance");
        }
        else{
            System.out.println("Invalid Withdrawal Amount");
        }
    }

    public void displayAccountDetails()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Remaining Balance: " + balance);

    }
}