```java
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
                    viewStudents();
                    break;

                case 3:
                    enterMarks(sc);
                    break;

                case 4:
                    calculateResults();
                    break;

                case 5:
                    searchStudent(sc);
                    break;

                case 6:
                    displayReportCard(sc);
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

    // Add Student
    static void addStudent(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.rollNumber == roll) {
                System.out.println("Roll Number Already Exists!");
                return;
            }
        }

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(roll, name, 0, 0, 0, 0, 0);

        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    // View Students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\n========== STUDENT DETAILS ==========");

        for (Student s : students) {

            System.out.println("Roll Number: " + s.rollNumber);
            System.out.println("Student Name: " + s.name);
            System.out.println("------------------------------------");
        }
    }

    // Enter Marks
    static void enterMarks(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.rollNumber == roll) {

                s.tamil = readMarks(sc, "Tamil");
                s.english = readMarks(sc, "English");
                s.maths = readMarks(sc, "Maths");
                s.science = readMarks(sc, "Science");
                s.social = readMarks(sc, "Social");

                System.out.println("Marks Added Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Read and validate marks
    static int readMarks(Scanner sc, String subject) {

        int marks;

        do {
            System.out.print("Enter " + subject + " Marks (0-100): ");
            marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks! Enter between 0 and 100.");
            }

        } while (marks < 0 || marks > 100);

        return marks;
    }

    // Calculate Results
    static void calculateResults() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for (Student s : students) {

            int total = s.calculateTotal();
            double percentage = s.calculatePercentage();

            System.out.println("\nStudent: " + s.name);
            System.out.println("Total Marks: " + total + "/500");
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Grade: " + s.calculateGrade());

            if (s.tamil >= 35 && s.english >= 35 &&
                s.maths >= 35 && s.science >= 35 &&
                s.social >= 35) {

                System.out.println("Result: PASS");

            } else {
                System.out.println("Result: FAIL");
            }
        }
    }

    // Search Student
    static void searchStudent(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.rollNumber == roll) {

                System.out.println("Student Found!");
                System.out.println("Roll Number: " + s.rollNumber);
                System.out.println("Name: " + s.name);
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Display Report Card
    static void displayReportCard(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        for (Student s : students) {

            if (s.rollNumber == roll) {

                System.out.println("\n========== REPORT CARD ==========");
                System.out.println("Roll Number: " + s.rollNumber);
                System.out.println("Name: " + s.name);
                System.out.println("Tamil: " + s.tamil);
                System.out.println("English: " + s.english);
                System.out.println("Maths: " + s.maths);
                System.out.println("Science: " + s.science);
                System.out.println("Social: " + s.social);
                System.out.println("---------------------------------");
                System.out.println("Total: " + s.calculateTotal() + "/500");
                System.out.printf("Percentage: %.2f%%\n",
                        s.calculatePercentage());
                System.out.println("Grade: " + s.calculateGrade());

                if (s.tamil >= 35 && s.english >= 35 &&
                    s.maths >= 35 && s.science >= 35 &&
                    s.social >= 35) {

                    System.out.println("Result: PASS");

                } else {
                    System.out.println("Result: FAIL");
                }

                System.out.println("=================================");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }
}
```
