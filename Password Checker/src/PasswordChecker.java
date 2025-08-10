import java.util.Scanner;

/**
 * PasswordChecker.java
 * ---------------------
 * This program prompts the user to enter a password and checks
 * if it meets the required password policy:
 *
 * - Exactly 5 characters in length
 * - Includes at least one uppercase letter
 * - Includes at least one lowercase letter
 * - Includes at least one digit
 *
 * No whitespace is allowed in the password. If the password meets
 * all criteria, the program outputs a valid message. Otherwise,
 * it provides a detailed invalid message.
 *
 * Author: Mark Hiles
 * Date: June 6, 2025
 */

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String inputPassword = scanner.next();

        boolean isValidLength = inputPassword.length() == 5;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        if (isValidLength) {
            char c0 = inputPassword.charAt(0);
            char c1 = inputPassword.charAt(1);
            char c2 = inputPassword.charAt(2);
            char c3 = inputPassword.charAt(3);
            char c4 = inputPassword.charAt(4);

            if (Character.isUpperCase(c0) || Character.isUpperCase(c1) ||
                    Character.isUpperCase(c2) || Character.isUpperCase(c3) ||
                    Character.isUpperCase(c4)) {
                hasUpper = true;
            }

            if (Character.isLowerCase(c0) || Character.isLowerCase(c1) ||
                    Character.isLowerCase(c2) || Character.isLowerCase(c3) ||
                    Character.isLowerCase(c4)) {
                hasLower = true;
            }

            if (Character.isDigit(c0) || Character.isDigit(c1) ||
                    Character.isDigit(c2) || Character.isDigit(c3) ||
                    Character.isDigit(c4)) {
                hasDigit = true;
            }
        }

        if (isValidLength && hasUpper && hasLower && hasDigit) {
            System.out.println("The provided password is valid.");
        } else {
            System.out.println("The provided password is invalid because it must be five characters in length and include at least one digit, at least one uppercase, and at least one lowercase character. Please try again.");
        }

        scanner.close();
    }
}

/*
------------------------------
Sample Output 1 (Valid)
------------------------------
Enter a password: Ab3cD
The provided password is valid.

------------------------------
Sample Output 2 (Too short)
------------------------------
Enter a password: A3cD
The provided password is invalid because it must be five characters in length and include at least one digit, at least one uppercase, and at least one lowercase character. Please try again.

------------------------------
Sample Output 3 (Missing digit)
------------------------------
Enter a password: AbcDe
The provided password is invalid because it must be five characters in length and include at least one digit, at least one uppercase, and at least one lowercase character. Please try again.

------------------------------
Sample Output 4 (Missing uppercase)
------------------------------
Enter a password: abc12
The provided password is invalid because it must be five characters in length and include at least one digit, at least one uppercase, and at least one lowercase character. Please try again.

------------------------------
Sample Output 5 (Missing lowercase)
------------------------------
Enter a password: ABC12
The provided password is invalid because it must be five characters in length and include at least one digit, at least one uppercase, and at least one lowercase character. Please try again.
*/