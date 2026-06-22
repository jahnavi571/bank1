package com.devops;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 0;

        int choice = sc.nextInt();

        if (choice == 1) {   // Deposit
            int amount = sc.nextInt();
            balance = balance + amount;
            System.out.println(balance);
        }
        else if (choice == 2) {  // Withdraw
            int amount = sc.nextInt();
            if (amount <= balance)
                balance = balance - amount;
            else
                System.out.println("Low balance");
            System.out.println(balance);
        }
        else if (choice == 3) {  // Check balance
            System.out.println(balance);
        }
    }
}
