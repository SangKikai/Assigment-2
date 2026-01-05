
import java.util.Scanner;

public class Excer2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Fullname: ");
        String fullname = scanner.nextLine();

        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter Hometown: ");
        String hometown = scanner.nextLine();

        System.out.print("Enter GPA: ");
        float gpa = scanner.nextFloat();
        scanner.nextLine();

        System.out.print("Enter Major: ");
        String major = scanner.nextLine();

        System.out.print("Scholarship: ");
        boolean scholarship = scanner.nextBoolean();

        System.out.println(
                "Fullname: " + fullname
                + "\nStudent ID: " + studentId
                + "\nHometown: " + hometown
                + "\nGPA: " + gpa
                + "\nMajor: " + major
                + "\nScholarship: " + scholarship
        );
    }
}

