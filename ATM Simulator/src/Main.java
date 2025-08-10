import java.util.Scanner;

/**
 * Main.java
 * ------------------
 * This program simulates a simple one-transaction ATM.
 * The user can choose to check balance, deposit, withdraw, or quit.
 *
 * Author: Mark Hiles
 * Date: June 9, 2025
 */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initial account balance
        double balance = 100.00;

        // Display menu
        System.out.println("1. Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdrawal");
        System.out.println("4. Quit");
        System.out.print("\nEnter the number for your desired transaction: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                // Balance
                System.out.printf("Your current balance is $%.2f\n", balance);
                break;

            case 2:
                // Deposit
                System.out.print("Enter the amount to deposit: ");
                double depositAmount = scanner.nextDouble();
                balance += depositAmount;
                System.out.printf("Your current balance is $%.2f\n", balance);
                break;

            case 3:
                // Withdrawal
                System.out.print("Enter the amount to withdraw: ");
                double withdrawAmount = scanner.nextDouble();
                if (withdrawAmount <= balance) {
                    balance -= withdrawAmount;
                    System.out.printf("Your current balance is $%.2f\n", balance);
                } else {
                    System.out.println("Insufficient funds.");
                    System.out.printf("Your current balance is $%.2f\n", balance);
                }
                break;

            case 4:
                // Quit
                System.out.println("Good-bye.");
                break;

            default:
                // Invalid choice
                System.out.println("Invalid menu choice.");
                break;
        }

        scanner.close();
    }
}

/*
Sample Output 1:
----------------
1. Balance
2. Deposit
3. Withdrawal
4. Quit

Enter the number for your desired transaction: 1
Your current balance is $100.00

Sample Output 2:
----------------
1. Balance
2. Deposit
3. Withdrawal
4. Quit

Enter the number for your desired transaction: 2
Enter the amount to deposit: 50.5
Your current balance is $150.50

Sample Output 3:
----------------
1. Balance
2. Deposit
3. Withdrawal
4. Quit

Enter the number for your desired transaction: 3
Enter the amount to withdraw: 200
Insufficient funds.
Your current balance is $100.00

Sample Output 4:
----------------
1. Balance
2. Deposit
3. Withdrawal
4. Quit

Enter the number for your desired transaction: 4
Good-bye.

 */