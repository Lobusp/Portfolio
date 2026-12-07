import java.util.InputMismatchException;
import java.util.Scanner;
import MyPackage.MyClass;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n-----------------------------------------");
            System.out.println("        M E N U  O P T I O N S");
            System.out.println("-----------------------------------------");
            System.out.println("[1] - Temperature Converter");
            System.out.println("[2] - Even Number Checker");
            System.out.println("[3] - Inches to Centimeter Converter");
            System.out.println("[4] - Area of a Rectangle");
            System.out.println("[5] - Add Range of Numbers");
            System.out.println("[0] - Exit");
            System.out.print("\nEnter your Choice: ");

            try {
                choice = scanner.nextInt();

                if (choice == 1) {
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = scanner.nextDouble();
                    double fahrenheit = MyClass.celsiusToFahrenheit(celsius);
                    System.out.println("Equivalent Fahrenheit: " + fahrenheit);

                } else if (choice == 2) {
                    System.out.print("Enter a number: ");
                    int num = scanner.nextInt();
                    if (MyClass.isEven(num)) {
                        System.out.println(num + " is an Even number.");
                    } else {
                        System.out.println(num + " is an Odd number.");
                    }

                } else if (choice == 3) {
                    System.out.print("Enter measurement in inches: ");
                    double inches = scanner.nextDouble();
                    MyClass.inchesToCmConverter(inches);

                } else if (choice == 4) {
                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();
                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();
                    double area = MyClass.areaOfRectangle(length, width);
                    System.out.println("Area of Rectangle: " + area);

                } else if (choice == 5) {
                    System.out.print("Start Num: ");
                    int start = scanner.nextInt();
                    System.out.print("End Num: ");
                    int end = scanner.nextInt();
                    int sum = MyClass.addRangeOfNumbers(start, end);
                    System.out.println("The sum of the number between " + start + " and " + end + " is: " + sum);

                } else if (choice == 0) {
                    System.out.println("Exiting program...");

                } else {
                    System.out.println("Invalid choice! Please select a number between 0 and 5.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only (0-5).");
                scanner.nextLine(); // Clear invalid input from buffer
                choice = -1;
            }
        }

        scanner.close();
    }
}