//package Project;

public class SavingsAccount extends AccountLike
{
	public SavingsAccount(String accountName, double balance) {
		super(accountName,0.0, balance);
	}


	public double getBalance() {
		return super.getValue();
	}

	public void deposit(double amount) {
		super.addExpense(new Transaction(amount,"Deposit","",null,this));
	}

	public boolean spend(double amount) {
		if (amount <= 0) {
			System.out.println("Amount must be greater than 0");
			return false;
		}
		if (amount > value) {
			System.out.println("Not enough in " + name);
			return false;
		}
		value -= amount;
		return true;
	}

	public String toString() 
	{
		return name + "Balance: $" + value;
	}
}
