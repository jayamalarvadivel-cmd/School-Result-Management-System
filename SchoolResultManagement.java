import java.util.Scanner;
import java.util.ArrayList;

public class SchoolResultManagement {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" SCHOOL RESULT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Enter Student Marks");
            System.out.println("4. Calculate Results");
            System.out.println("5. Search Student");
            System.out.println("6. Display Report Card");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    System.out.println("View Students Selected");
                    break;

                case 3:
                    System.out.println("Enter Student Marks Selected");
                    break;

                case 4:
                    System.out.println("Calculate Results Selected");
                    break;

                case 5:
                    System.out.println("Search Student Selected");
                    break;

                case 6:
                    System.out.println("Display Report Card Selected");
                    break;

                case 7:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    static void addStudent(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(roll, name, 0, 0, 0, 0, 0);

        students.add(student);

        System.out.println("Student Added Successfully!");
    }
}
