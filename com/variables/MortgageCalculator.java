package com.variables;

import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {

    public static void main(String[] args) {
        final int MONTHS_IN_YEAR = 12;
        final int PERCENT = 100;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Principal: ");
        double principal = scanner.nextDouble();

        System.out.print("Annual Interest Rate: ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Period (Years): ");
        int years = scanner.nextInt();

        double monthlyInterestRate =
                annualInterestRate / PERCENT / MONTHS_IN_YEAR;

        int numberOfPayments = years * MONTHS_IN_YEAR;

        double mortgage;

        if (monthlyInterestRate == 0) {
            mortgage = principal / numberOfPayments;
        } else {
            mortgage = principal
                    * monthlyInterestRate
                    * Math.pow(1 + monthlyInterestRate, numberOfPayments)
                    / (Math.pow(1 + monthlyInterestRate, numberOfPayments) - 1);
        }

        String formattedMortgage =
                NumberFormat.getCurrencyInstance().format(mortgage);

        System.out.println("Mortgage: " + formattedMortgage);

        scanner.close();
    }
}