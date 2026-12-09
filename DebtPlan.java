//package Project;

public class DebtPlan 
{
    private double principal;
    private double apr;

    public DebtPlan(double principal, double apr) 
    {
        this.principal = principal;
        this.apr = apr;
    }

    public double getPrincipal() 
    {
        return principal;
    }

    public double getApr() 
    {
        return apr;
    }

    public double getMonthlyRate() 
    {
        return (apr / 100.0) / 12.0;
    }

    public double getMonthlyInterest() 
    {
        return principal * getMonthlyRate();
    }

    public int calculateMonthsToPayoff(double monthlyPayment) 
    {
        double monthlyRate = getMonthlyRate();
        if (monthlyPayment <= principal * monthlyRate) 
        {
            return -1;
        }

        double balance = principal;
        int months = 0;

        while (balance > 0) 
        {
            double interest = balance * monthlyRate;
            balance += interest;
            if (balance <= monthlyPayment) 
            {
                balance = 0;
            }
             else 
            {
                balance -= monthlyPayment;
            }
            months++;
        }

        return months;
    }

    public double calculateTotalPaidForPayment(double monthlyPayment) 
    {
        double monthlyRate = getMonthlyRate();
        if (monthlyPayment <= principal * monthlyRate) 
        {
            return -1.0;
        }

        double balance = principal;
        double totalPaid = 0.0;

        while (balance > 0) 
        {
            double interest = balance * monthlyRate;
            balance += interest;
            if (balance <= monthlyPayment) 
            {
                totalPaid += balance;
                balance = 0;
            } else 
            {
                balance -= monthlyPayment;
                totalPaid += monthlyPayment;
            }
        }

        return totalPaid;
    }

    public double calculateRequiredPayment(int months) 
    {
        double monthlyRate = getMonthlyRate();
        if (monthlyRate == 0) 
        {
            return principal / months;
        }
        double factor = Math.pow(1 + monthlyRate, months);
        return principal * (monthlyRate * factor) / (factor - 1);
    }
}