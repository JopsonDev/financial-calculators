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
        double monthlyInterestPayments = principal * (monthlyInterest * Math.pow(1 + monthlyInterest, n)) / (Math.pow(1 + monthlyInterest, n) - 1);
        double totalInterest = (monthlyInterestPayments * n) - principal;
        System.out.println("Your $" + principal + " loan at " + interestRate + "% interest for " + loanLength + " years");
        System.out.printf("would have a %.2f with a total inerest of %.2f", monthlyInterestPayments, totalInterest);
       // principla = userinput;
       // interest rate = useriput;
       // loan length = userinput;

        // display expected monthly payments
        // total interest

        // formula M = P * (1 + i)^n / ((1 + i)^n ) - 1)
    }
}
