//package Project;

public class BudgetAccount 
{
    private String accountName;
    private double balance;

    public BudgetAccount(String accountName, double balance) 
    {
        this.accountName = accountName;
        this.balance = balance;
    }

    public String getAccountName() 
    {
        return accountName;
    }

    public double getBalance() 
    {
        return balance;
    }

    public void deposit(double amount) 
    {
        if (amount > 0) 
            {
            balance += amount;
        } else 
            {
            System.out.println("Deposit must be greater than 0");
        }
    }

    public boolean spend(double amount) 
    {
        if (amount <= 0) 
        {
            System.out.println("Amount must be greater than 0");
            return false;
        }
        if (amount > balance) 
        {
            System.out.println("Not enough in " + accountName);
            return false;
        }
        balance -= amount;
        return true;
    }

    public String toString() 
    {
        return accountName + "Balance: $" + balance;
    }
}