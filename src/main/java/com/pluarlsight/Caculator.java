package com.pluarlsight;

import java.util.Scanner;

public class Caculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Which caculator do you need?\n1 = Mortgage Calculator\n2 = Future Value\n3 = Present Value\n4 = Quit Program");
        System.out.print("Input: ");
        int choice = myScanner.nextInt();

        switch(choice) {
            case 1 -> calculator1(myScanner);
            case 2 -> calculator2(myScanner);
            case 3 -> calculator3(myScanner);
            default -> System.out.println("Have a good day!");
        }

    }
    public static void calculator1(Scanner c1Scanner){
        System.out.print("Please enter principal: ");
        double principal = c1Scanner.nextDouble();

        System.out.print("Please enter interest rate: ");
        double interestRate = c1Scanner.nextDouble();

        System.out.print("Please enter the loan length: ");
        int loanLength = c1Scanner.nextInt();

        double n = loanLength * 12;
        double monthlyInterest = (interestRate / 100) / 12;
        double monthlyPayment = principal * (monthlyInterest * Math.pow(1 + monthlyInterest, n)) / (Math.pow(1 + monthlyInterest, n) - 1);
        double totalInterest = (monthlyPayment * n) - principal;

        System.out.printf("Your $%,.2f loan at " + interestRate + "%% interest for " + loanLength + " years would have a $%,.2f with a total interest of $%,.2f", principal, monthlyPayment, totalInterest);
    }
    public static void calculator2(Scanner c2Scanner){
        System.out.print("Please enter how much are you depositing: ");
        double deposit = c2Scanner.nextDouble();

        System.out.print("Please enter the interest rate: ");
        double interRate = c2Scanner.nextDouble();

        System.out.print("Please enter the deposit length in years: ");
        int length = c2Scanner.nextInt();

        double finalValue = deposit * Math.pow((1 + ((interRate / 100) / 365)),(365 * length));
        double interestEarned = finalValue - deposit;

        System.out.printf("With your deposit of %,.2f in a CD that earns " + interRate + "%% interest and matures in %d years, your CD's ending balance will be $%,.2f and you would have earned %,.2f in interest.", deposit, length, finalValue, interestEarned);
    }
    public static void calculator3(Scanner c3Scanner){
        System.out.print("Monthly Payout: ");
        double monthlyPayout = c3Scanner.nextDouble();

        System.out.print("Expected Interest Rate: ");
        double inRate = c3Scanner.nextDouble();

        System.out.print("Years to Pay Out: ");
        int yearPayOut = c3Scanner.nextInt();
        double months = yearPayOut * 12;

        double rate = (inRate / 100) / 12;
        double dueToday = monthlyPayout * (1 - Math.pow((1 + rate), -months)) / rate;
        System.out.printf("To fund an annuity that pays $%,.2f monthly for %d amd earns am expected " + inRate + "%% interest, you would need to invest $%,.2f today", monthlyPayout, yearPayOut, dueToday);
    }
}
