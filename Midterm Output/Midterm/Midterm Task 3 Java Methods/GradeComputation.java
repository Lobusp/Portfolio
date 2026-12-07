import java.util.Scanner;
public class GradeComputation {

    // Method 1 get average
    public static double getAverage(double gr1, double gr2, double gr3){
        double ave = (gr1+gr2+gr3)/3;
        return ave;
    }

    // Method 2 get remarks
    public static String getRemarks(double ave){
        if (ave >= 60){
            return "Passed";
        } else {
            return "Failed";
        }
    }
    //method 3 get equiv
    public static char getEquiv(double ave){
        if (ave >= 90){
            return 'A';
        } else if (ave>= 83){
            return 'B';
        } else if (ave>= 75){
            return 'C';
        } else if (ave>= 60){
            return 'D';
        } else{
            return 'F';
        }
    }

    // Method 4 display result
    public static void displayResult(double result) {

        double a = result;
        String remarks = getRemarks(a);
        char equiv = getEquiv(a);
        System.out.println("-------------------------------");
        System.out.printf("Average is       : %.2f\n", a);
        System.out.println("Letter grade is  : " + equiv);
        System.out.println("Remarks is       : " + remarks);
        System.out.println("-------------------------------");
    }

    // Method 5 display Student info
    public static void studInfo(String studNum, String studName, String course, String yearLevel) {
        System.out.println("-------------------------------");
        System.out.println("Students Number  : " + studNum);
        System.out.println("Students Name    : " + studName);
        System.out.println("Course           : " + course);
        System.out.println("Year Level       : " + yearLevel);
        System.out.println("-------------------------------");
    }
    // Main
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Number: ");
        String studNum = input.nextLine();
        System.out.print("Enter Student Name: ");
        String studName = input.nextLine();
        System.out.print("Enter Course: ");
        String course = input.nextLine();
        System.out.print("Enter Year Level: ");
        String yearLevel = input.nextLine();

        studInfo(studNum, studName, course, yearLevel);

        System.out.println("Enter Grades: ");
        System.out.print("Grade 1        : ");
        double grade1 = input.nextDouble();
        System.out.print("Grade 2        : ");
        double grade2 = input.nextDouble();
        System.out.print("Grade 3        : ");
        double grade3 = input.nextDouble();

        double a = getAverage(grade1, grade2, grade3);
        displayResult(a);

        input.close();
    }
}
