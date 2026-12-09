//package Project;

public class BudgetCategory 
{
    private String name;
    private double limit;
    private double spent;
    private int count;

    public BudgetCategory(String name, double limit) 
    {
        this.name = name;
        this.limit = limit;
        this.spent = 0.0;
        this.count = 0;
    }

    public String getName() 
    {
        return name;
    }

    public double getLimit() 
    {
        return limit;
    }

    public double getSpent() 
    {
        return spent;
    }

    public int getCount()
    {
        return count;
    }

    public void setLimit(double newLimit) 
    {
        if (newLimit > 0) 
        {
            this.limit = newLimit;
        }
        else 
        {
            System.out.println("limit has to be greater than 0");
        }
    }

    public void addExpense(double amount) 
    {
        if (amount > 0) 
        {
            spent += amount;
            count++;
        }
         else 

        {
            System.out.println("Amount has to be greater than 0");
        }
    }

    public double getPercentUsed() 
    {
        if (limit <= 0) 
        {
            return 0.0;
        }
        return (spent / limit) * 100.0;
    }

    public double getAverageExpense() 
    {
        if (count == 0) 
        {
            return 0.0;
        }
        return spent / count;
    }

    public String getStatus() 
    {
        if (spent > limit) 
        {
            return "OVER LIMIT";
        }
         else if (getPercentUsed() >= 80.0) 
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
        return name + " Spent: $" + spent + " / $" + limit;
    }
}