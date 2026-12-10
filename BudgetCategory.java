//package Project;

public class BudgetCategory extends AccountLike
{
	public BudgetCategory(String name, double limit) 
	{
		super(name,limit,0.0);
	}

	public double getSpent() 
	{
		return super.getValue();
	}

	public int getCount()
	{
		return super.history.size();
	}

	public double getAverageExpense() 
	{
		return super.getAverageTransferValue();
	}

	public String getStatus() 
	{
		if (value > limit) 
		{
			return "OVER LIMIT";
		}
		else if (getPercentUtilized() >= 80.0) 
		{
			return "CLOSE TO LIMIT";
		}
		else 
		{
			return "OK";
		}
	}

	public String toString() 
	{
		return name + " Spent: $" + value + " / $" + limit;
	}
}
