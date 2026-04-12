package com.pluarlsight;

import java.util.Scanner;

public class Caculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Please enter principal: ");
        double principal = myScanner.nextDouble();

        System.out.print("Please enter interest rate: ");
        double interestRate = myScanner.nextDouble();

        System.out.print("Please enter the loan length: ");
        int loanLength = myScanner.nextInt();

        double rate = interestRate / 100;
        double n = loanLength * 12;
        double monthlyInterest = rate / 12;
        double monthlyPayment = principal * (monthlyInterest * Math.pow(1 + monthlyInterest, n)) / (Math.pow(1 + monthlyInterest, n) - 1);
        double totalInterest = (monthlyPayment * n) - principal;

        System.out.printf("Your $%,.2f loan at " + interestRate + "%% interest for " + loanLength + " years would have a $%,.2f with a total interest of $%,.2f", principal, monthlyPayment, totalInterest);
    }
}
