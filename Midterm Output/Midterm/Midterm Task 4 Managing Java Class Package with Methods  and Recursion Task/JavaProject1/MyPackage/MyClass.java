package MyPackage;

public class MyClass {
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void inchesToCmConverter(double inches) {
        double centimeters = inches * 2.4;
        System.out.println(inches + " inches is " + centimeters + " centimeters.");
    }

    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }

    public static int addRangeOfNumbers(int startNumber, int endNumber) {
        if (startNumber > endNumber) {
            return 0;
        }

        return startNumber + addRangeOfNumbers(startNumber + 1, endNumber);
    }
}
