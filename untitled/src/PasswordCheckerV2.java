import java.util.Scanner;

/**
 * PasswordCheckerV2.java
 * ---------------------
 * This program validates a user-entered password based on specific rules:
 * - Minimum 5 characters in length.
 * - At least one uppercase letter.
 * - At least one lowercase letter.
 * - At least one digit.
 *
 * It uses loops for validation and provides clear error messages.
 *
 * Author: Mark Hiles (adapted for V2)
 * Date: June 23, 2025
 */

public class PasswordCheckerV2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input

        String inputPassword;    // Stores the password entered by the user
        boolean isValidLength;   // Flag for password length validation

        // Loop to get password until it's at least 5 characters long
        do {
            System.out.print("Enter a password (at least 5 characters): ");
            inputPassword = scanner.next(); // Read password (no whitespace allowed)

            isValidLength = inputPassword.length() >= 5; // Check length

            if (!isValidLength) {
                System.out.println("Error: Password must be at least 5 characters. Try again.");
            }
        } while (!isValidLength); // Continue if length is invalid

        // Flags to track if rules are met
        boolean hasUpper = false; // Checks for uppercase
        boolean hasLower = false; // Checks for lowercase
        boolean hasDigit = false; // Checks for digit

        // Loop through each character to check for uppercase, lowercase, and digits
        for (int i = 0; i < inputPassword.length(); i++) {
            char ch = inputPassword.charAt(i); // Current character

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
            if (Character.isLowerCase(ch)) {
                hasLower = true;
            }
            if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        boolean overallValid = true; // Assume valid until a rule fails

        // Check each rule and print specific error messages if a rule fails
        if (!hasUpper) {
            System.out.println("Error: Password does not include an uppercase character.");
            overallValid = false;
        }

        if (!hasLower) {
            System.out.println("Error: Password does not include a lowercase character.");
            overallValid = false;
        }

        if (!hasDigit) {
            System.out.println("Error: Password does not include a digit or number.");
            overallValid = false;
        }

        // Final validation message
        if (overallValid) {
            System.out.println("The provided password is valid.");
        }

        scanner.close(); // Close the scanner
    }
}
/*
Sample Runs:

Run 1 (Too short password, then valid):
Enter a password (at least 5 characters): abc
Error: Password must be at least 5 characters. Try again.
Enter a password (at least 5 characters): Abc12
The provided password is valid.

Run 2 (Missing uppercase):
Enter a password (at least 5 characters): abcde12
Error: Password does not include an uppercase character.

Run 3 (Missing lowercase):
Enter a password (at least 5 characters): ABCDE12
Error: Password does not include a lowercase character.

Run 4 (Missing digit):
Enter a password (at least 5 characters): AbcdefG
Error: Password does not include a digit or number.

Run 5 (Multiple errors - missing uppercase and digit):
Enter a password (at least 5 characters): abcdefg
Error: Password does not include an uppercase character.
Error: Password does not include a digit or number.

Run 6 (Valid password):
Enter a password (at least 5 characters): P@ssW0rd
The provided password is valid.
*/
