package com.pluarlsight;

import java.util.Scanner;

public class Caculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
/*        System.out.print("Please enter principal: ");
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

        System.out.printf("Your $%,.2f loan at " + interestRate + "%% interest for " + loanLength + " years would have a $%,.2f with a total interest of $%,.2f", principal, monthlyPayment, totalInterest);*/
        // calculator 2
        System.out.print("Please enter how much are you depositing: ");
        double deposit = myScanner.nextDouble();

        System.out.print("Please enter the interest rate: ");
        double interestRate = myScanner.nextDouble();

        System.out.print("Please enter the deposit length in years: ");
        int length = myScanner.nextInt();

        double finalValue = deposit * Math.pow((1 + ((interestRate / 100) / 365)),(365 * length));
        double interestEarned = finalValue - deposit;

        System.out.printf("With your deposit of %,.2f in a CD that earns " + interestRate + "%% interest and matures in %d years, your CD's ending balance will be $%,.2f and you would have earned %,.2f in interest.", deposit, length, finalValue, interestEarned);
        //deposit = user in
        //interest rate = user in
        //years == user in

        //display future value
        // total interest earned
        // future value == p * (1 +(r/ 365)) ^ (365 * t)
    }
}
