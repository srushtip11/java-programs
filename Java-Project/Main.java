import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();

    static String[] subjects = {
        "English", "Java", "DBMS", "Maths", "Computer Networks"
    };

    // Read valid integer input
    public static int readNumber(String message, int min, int max) {

        int number;

        while (true) {

            System.out.print(message);

            try {
                number = Integer.parseInt(sc.nextLine());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println("Enter a number between "
                        + min + " and " + max);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Add Student
    public static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int roll = readNumber("Enter Roll Number: ", 1, 999999);

        for (Student s : students) {

            if (s.getRollNo() == roll) {
                System.out.println("Roll Number already exists!");
                return;
            }
        }

        Student student = new Student(roll, name);

        System.out.println("\nEnter Marks (0 to 100)");

        for (String subject : subjects) {

            int marks = readNumber(
                    subject + ": ", 0, 100);

            student.addSubject(new Subject(subject, marks));
        }

        students.add(student);

        System.out.println("\nStudent Added Successfully!");
    }

    // Display All Students
    public static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        ArrayList<Student> sorted = new ArrayList<>(students);

        Collections.sort(sorted, new Comparator<Student>() {
            public int compare(Student a, Student b) {

                Result r1 = new Result(a);
                Result r2 = new Result(b);

                return Double.compare(
                        r2.calculatePercentage(),
                        r1.calculatePercentage());
            }
        });

        System.out.println("\n========== STUDENT RESULTS ==========");

        int rank = 1;

        for (Student s : sorted) {

            Result r = new Result(s);

            System.out.println("\nRank: " + rank++);
            System.out.println("Roll Number: " + s.getRollNo());
            System.out.println("Name: " + s.getName());

            System.out.println("Total: " + r.calculateTotal() + "/500");

            System.out.println("Percentage: " + r.calculatePercentage() + "%");

            System.out.println("Grade: " + r.calculateGrade());

            if (r.isPass()) {
                System.out.println("Result: PASS");
            } else {
                System.out.println("Result: FAIL");
            }

            System.out.println("----------------------------");
        }
    }

    // Search Student
    public static void searchStudent() {

        int roll = readNumber("Enter Roll Number: ", 1, 999999);

        for (Student s : students) {

            if (s.getRollNo() == roll) {

                Result r = new Result(s);

                System.out.println("\nStudent Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Roll Number: " + s.getRollNo());
                System.out.println("Total: " + r.calculateTotal());
                System.out.println("Percentage: " + r.calculatePercentage() + "%");
                System.out.println("Grade: " + r.calculateGrade());

                System.out.println("Result: " + (r.isPass() ? "PASS" : "FAIL"));
            return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Display Topper
    public static void displayTopper() {

        if (students.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {

            Result r1 = new Result(s);
            Result r2 = new Result(topper);

            if (r1.calculatePercentage()
                    > r2.calculatePercentage()) {

                topper = s;
            }
        }

        Result result = new Result(topper);

        System.out.println("\n========== CLASS TOPPER ==========");
        System.out.println("Name: " + topper.getName());
        System.out.println("Roll Number: " + topper.getRollNo());
        System.out.println("Percentage: " + result.calculatePercentage() + "%");
        System.out.println("Grade: " + result.calculateGrade());
    }

    // Display Failed Students
    public static void displayFailed() {

        boolean found = false;

        System.out.println("\n========== FAILED STUDENTS ==========");

        for (Student s : students) {

            Result r = new Result(s);

            if (!r.isPass()) {

                System.out.println("Name: " + s.getName());
                System.out.println("Roll Number: " + s.getRollNo());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Failed Students!");
        }
    }

    // Main Menu
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" STUDENT RESULT MANAGEMENT");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Results");
            System.out.println("3. Search Student");
            System.out.println("4. Display Class Topper");
            System.out.println("5. Display Failed Students");
            System.out.println("6. Exit");

            choice = readNumber("Enter Your Choice: ", 1, 6);

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    displayTopper();
                    break;

                case 5:
                    displayFailed();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.out.println("Program Closed.");
                    break;
            }

        } while (choice != 6);

        sc.close();
    }
}
