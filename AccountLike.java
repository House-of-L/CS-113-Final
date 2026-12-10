import java.util.ArrayList;
public class AccountLike{

	protected String name;
	protected double limit;
	protected double value;
	protected ArrayList<Transaction> history;
	public AccountLike(String name,double limit, double value){
		this.name = name;
		this.limit = limit;
		this.value = value;
		this.history = new ArrayList<Transaction>();
	}

	public AccountLike(String name,double limit){
		this.name = name;
		this.limit = limit;
		this.value = 0.0;
		this.history = new ArrayList<Transaction>();
	}

	public String getName() { return name; }
	public double getLimit() { return limit; }
	public double getValue() { return value; }


	public void setLimit(double newLimit) {
		if (newLimit < 0) {
			throw new IllegalArgumentException("limit has to be greater than 0");
		}
		else {
			this.limit = newLimit;
		}
	}

	public void addExpense(Transaction trans) {
		if (trans.getAmount() > 0) {
			value += trans.getAmount();
			history.add(trans);
		}
		else {
			throw new IllegalArgumentException("Amount has to be greater than 0");
		}
	}

	public double getPercentUtilized() {

		if (limit <= 0) { throw new ArithmeticException("Division by Zero"); }
		return (value / limit) * 100.0;
	}

	public double getAverageTransferValue() 
	{
		int count = this.history.size();
		if (count == 0) 
		{
			return 0.0;
		}
		return value / count;
	}
	public String toString() 
	{
		return name + " Amount: $" + value;
	}

}
