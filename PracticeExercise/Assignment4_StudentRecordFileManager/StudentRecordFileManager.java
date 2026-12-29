
import java.io.*;
import java.util.Scanner;

// Student class
class Student {

    int id;
    String name;
    String email;
    String course;

    public Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String toFileFormat() {
        return id + "," + name + "," + email + "," + course;
    }

    public void display() {
        System.out.println("-----------------------------------");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
    }
}

// Main class
public class StudentRecordFileManager {

    static final String FILE_NAME = "students.txt";

    static Scanner sc = new Scanner(System.in);

    // Read a positive integer
    public static int readId() {

        while (true) {
            try {
                System.out.print("Enter Student ID: ");
                int id = Integer.parseInt(sc.nextLine());

                if (id <= 0) {
                    System.out.println("ID must be positive.");
                    continue;
                }

                return id;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a numeric ID.");
            }
        }
    }

    // Read and validate text fields
    public static String readText(String message) {

        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("This field cannot be empty.");
            } else if (value.contains(",")) {
                System.out.println("Commas are not allowed in this field.");
            } else {
                return value;
            }
        }
    }

    // Check whether student ID already exists
    public static boolean studentExists(int id) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        int existingId = Integer.parseInt(data[0]);

                        if (existingId == id) {
                            return true;
                        }

                    } catch (NumberFormatException e) {
                        // Ignore malformed record IDs
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error checking student records: "
                    + e.getMessage());
        }

        return false;
    }

    // Add student record
    public static void addStudent() {

        System.out.println("\n===== ADD STUDENT =====");

        int id = readId();

        if (studentExists(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        String name = readText("Enter Student Name: ");
        String email = readText("Enter Email: ");
        String course = readText("Enter Course: ");

        Student student = new Student(id, name, email, course);

        // Append mode: existing records are not overwritten
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME, true))) {

            bw.write(student.toFileFormat());
            bw.newLine();

            System.out.println("Student record added successfully!");

        } catch (IOException e) {
            System.out.println("Error saving record: " + e.getMessage());
        }
    }

    // View all student records
    public static void viewStudents() {

        System.out.println("\n===== ALL STUDENT RECORDS =====");

        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("No student records found.");
            return;
        }

        boolean found = false;

        try (BufferedReader br = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);

                        Student student = new Student(
                                id, data[1], data[2], data[3]);

                        student.display();
                        found = true;

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid student record.");
                    }

                } else {
                    System.out.println("Skipping malformed record.");
                }
            }

            if (!found) {
                System.out.println("No valid student records found.");
            }

        } catch (IOException e) {
            System.out.println("Error reading records: " + e.getMessage());
        }
    }

    // Search student by ID
    public static void searchStudent() {

        System.out.println("\n===== SEARCH STUDENT =====");

        int searchId = readId();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No student records found.");
            return;
        }

        boolean found = false;

        try (BufferedReader br = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);

                        if (id == searchId) {

                            Student student = new Student(
                                    id, data[1], data[2], data[3]);

                            student.display();
                            found = true;
                            break;
                        }

                    } catch (NumberFormatException e) {
                        // Skip invalid record
                    }
                }
            }

            if (!found) {
                System.out.println("Student with ID "
                        + searchId + " not found.");
            }

        } catch (IOException e) {
            System.out.println("Error searching records: "
                    + e.getMessage());
        }
    }

    // Main menu
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT RECORD FILE MANAGER =====");
            System.out.println("1. Add Student Record");
            System.out.println("2. View All Student Records");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {

                case "1":
                    addStudent();
                    break;

                case "2":
                    viewStudents();
                    break;

                case "3":
                    searchStudent();
                    break;

                case "4":
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }
        }
    }
}
 
