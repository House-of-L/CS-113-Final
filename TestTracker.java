//package Project;

import java.util.ArrayList;
import java.util.Scanner;

public class TestTracker 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);

      
        ArrayList<BudgetAccount> accs = new ArrayList<BudgetAccount>();
        accs.add(new BudgetAccount("Checking", 500.0));
        accs.add(new BudgetAccount("Savings", 1000.0));

        ArrayList<BudgetCategory> cats = new ArrayList<BudgetCategory>();
        cats.add(new BudgetCategory("Food", 300.0));
        cats.add(new BudgetCategory("Transport", 150.0));
        cats.add(new BudgetCategory("Entertainment", 100.0));
        cats.add(new BudgetCategory("Utilities", 200.0));

        int choice = 0;

        while (choice != 4) 
        {
            System.out.println("\n1. Spend from Account & Log Expense");
            System.out.println("2. View Accounts & Categories");
            System.out.println("3. Debt Calculator");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = scan.nextInt();

            if (choice == 1) 
            {
                for (int i = 0; i < accs.size(); i++) 
                {
                    System.out.println((i + 1) + ". " + accs.get(i));
                }
                System.out.print("Pick account number: ");
                int aNum = scan.nextInt() - 1;

                for (int i = 0; i < cats.size(); i++) 
                {
                    System.out.println((i + 1) + ". " + cats.get(i));
                }
                System.out.print("Pick category number: ");
                int cNum = scan.nextInt() - 1;

                System.out.print("Enter amount ($): ");
                double amt = scan.nextDouble();

                if (aNum >= 0 && aNum < accs.size() 
                    && cNum >= 0 && cNum < cats.size()) 
                {
                    if (accs.get(aNum).spend(amt)) 
                    {
                        BudgetCategory c = cats.get(cNum);
                        c.addExpense(amt);
                        System.out.println("Percent used: " + c.getPercentUsed() + "%");
                        System.out.println("Average expense: $" + c.getAverageExpense());
                        System.out.println("Status: " + c.getStatus());
                    }
                } 
                else 
                {
                    System.out.println("Invalid account or category choice.");
                }
            } 
            else if (choice == 2) 
            {
                System.out.println("\nAccounts:");
                for (int i = 0; i < accs.size(); i++) 
                {
                    System.out.println(accs.get(i));
                }

                System.out.println("\nCategories:");
                for (int i = 0; i < cats.size(); i++) 
                {
                    System.out.println(cats.get(i) + " Avg: $" + cats.get(i).getAverageExpense() + " | Status: " + cats.get(i).getStatus());
                }
            } 
            else if (choice == 3) 
            {
                System.out.print("Enter debt balance: ");
                double bal = scan.nextDouble();
                System.out.print("Enter APR (%): ");
                double apr = scan.nextDouble();

                DebtPlan plan = new DebtPlan(bal, apr);

                System.out.print("Enter monthly payment: ");
                double pay = scan.nextDouble();
                System.out.println("Months to pay off: " + plan.calculateMonthsToPayoff(pay));
                System.out.println("Total paid: $" + plan.calculateTotalPaidForPayment(pay));

                System.out.print("Enter target months for required payment: ");
                int months = scan.nextInt();
                System.out.println("Required monthly payment: $" + plan.calculateRequiredPayment(months));
            } 
            else if (choice == 4) 
            {
                System.out.println("bye");
            } 
            else 
            {
                System.out.println("Please enter 1 to 4.");
            }
        }

        scan.close();
    }
}
