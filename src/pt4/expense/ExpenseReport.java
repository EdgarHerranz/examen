package pt4.expense;

import java.util.Date;
import java.util.List;

public class ExpenseReport {

    public void printReport(List<Expense> expenses) {
        int total = 0;
        int mealExpenses = 0;

        System.out.println("Expenses " + new Date());

        for (Expense expense : expenses) {
            mealExpenses += (expense.type == ExpenseType.DINNER || expense.type == ExpenseType.BREAKFAST) ? expense.amount : 0;
            total += expense.amount;

            printExpense(expense);
        }

        System.out.println("Meal expenses: " + mealExpenses);
        System.out.println("Total expenses: " + total);
    }

    private void printExpense(Expense expense) {
        String expenseName = getExpenseName(expense.type);

        if (isMealOverLimit(expense)) {
            System.out.println(expenseName + "\t" + expense.amount + "\tX");
        } else {
            System.out.println(expenseName + "\t" + expense.amount);
        }
    }

    private String getExpenseName(ExpenseType type) {
        switch (type) {
            case DINNER: return "Dinner";
            case BREAKFAST: return "Breakfast";
            case CAR_RENTAL: return "Car Rental";
            default: return "";
        }
    }

    private boolean isMealOverLimit(Expense expense) {
        return (expense.type == ExpenseType.DINNER && expense.amount > 5000)
                || (expense.type == ExpenseType.BREAKFAST && expense.amount > 1000);
    }
}