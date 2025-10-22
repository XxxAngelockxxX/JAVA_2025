package org.example;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        System.out.println("Загальний баланс: " + totalBalance);

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(monthYear,transactions);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);
        System.out.println("Кількість транзакцій за " + monthYear + ": " + transactionsCount);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть початкову та кінцевву дату періоду за який вам потрібен звіт у форматі dd-MM-yyyy");
        String StartData = scanner.next() ;
        String EndData = scanner.next() ;
        TransactionReportGenerator.printMaxAndMinExpensesByPeriod(transactions, StartData,EndData);
    }
}


