package org.example;
import java.time.LocalDate;
import java.util.List;
import java.time.format.DateTimeFormatter;
import java.util.*;

public abstract class TransactionReportGenerator {
    private TransactionReportGenerator(){

    }
    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printMaxAndMinExpensesByPeriod(List<Transaction> transactions, String startDate, String endDate) {
        Transaction maxExpense = null;
        Transaction minExpense = null;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        for (Transaction t : transactions) {
            try {
                LocalDate date = LocalDate.parse(t.getDate()); // перетворення з рядка в LocalDate

                if (!date.isBefore(start) && !date.isAfter(end) && t.getAmount() < 0) {
                    if (maxExpense == null || t.getAmount() > maxExpense.getAmount()) {
                        maxExpense = t;
                    }
                    if (minExpense == null || t.getAmount() < minExpense.getAmount()) {
                        minExpense = t;
                    }
                }
            } catch (Exception e) {
                System.out.println("Помилка обробки дати у транзакції: " + t.getDescription());
            }
        }

        System.out.println("=== Витрати за період " + startDate + " — " + endDate + " ===");
        if (maxExpense != null && minExpense != null) {
            System.out.println("Найменша витрата: " + minExpense.getDescription() + " (" + minExpense.getAmount() + ")");
            System.out.println("Найбільша витрата: " + maxExpense.getDescription() + " (" + maxExpense.getAmount() + ")");
        } else {
            System.out.println("Витрати за вказаний період не знайдено.");
        }
    }

}

