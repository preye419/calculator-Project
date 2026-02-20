import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double first = 0, second = 0;
        boolean validInput = false;

        // Read first number
        while (!validInput) {
            System.out.print("Enter the first number: ");
            if (scanner.hasNextDouble()) {
                first = scanner.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        }

        validInput = false;

        // Read second number
        while (!validInput) {
            System.out.print("Enter the second number: ");
            if (scanner.hasNextDouble()) {
                second = scanner.nextDouble();
                validInput = true;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        // Menu for operations
        System.out.println("Choose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        int choice = 0;
        validInput = false;

        while (!validInput) {
            System.out.print("Enter choice (1-4): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= 1 && choice <= 4) {
                    validInput = true;
                } else {
                    System.out.println("Invalid choice. Enter 1, 2, 3, or 4.");
                }
            } else {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
        }

        double result = 0;
        switch (choice) {
            case 1:
                result = first + second;
                System.out.println(first + " + " + second + " = " + result);
                break;
            case 2:
                result = first - second;
                System.out.println(first + " - " + second + " = " + result);
                break;
            case 3:
                result = first * second;
                System.out.println(first + " * " + second + " = " + result);
                break;
            case 4:
                if (second != 0) {
                    result = first / second;
                    System.out.println(first + " / " + second + " = " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
        }

        scanner.close();
    }
}
