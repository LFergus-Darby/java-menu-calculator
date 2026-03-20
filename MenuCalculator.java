import java.util.Scanner;

public class MenuCalculator {

```
public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    while (running) {

        System.out.println("\nCalculator Menu:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");

        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = num1 + num2;
            System.out.println("Result: " + result);
        }

        else if (choice == 2) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = num1 - num2;
            System.out.println("Result: " + result);
        }

        else if (choice == 3) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = num1 * num2;
            System.out.println("Result: " + result);
        }

        else if (choice == 4) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            if (num2 == 0) {
                System.out.println("Cannot divide by zero.");
            } else {
                double result = num1 / num2;
                System.out.println("Result: " + result);
            }
        }

        else if (choice == 5) {
            System.out.println("Exiting program...");
            running = false;
        }

        else {
            System.out.println("Invalid option.");
        }
    }

    scanner.close();
}
```

}
