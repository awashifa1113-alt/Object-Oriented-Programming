package Banking_System;

import java.util.Scanner;

public class Access {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Settings newAccount = new Settings("00-02-3536-373", 3000, "Shifa");
        int choice;
        boolean running = true;

        while (running) {
            System.out.println("----- Bank Menu -----");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();
                    newAccount.deposit(depositAmt);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();
                    newAccount.withdraw(withdrawAmt);
                    break;
                case 3:
                    System.out.println("Your current balance is: " + newAccount.getBalance());
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using the bank application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }









}
