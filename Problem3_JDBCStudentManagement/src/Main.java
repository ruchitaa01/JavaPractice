
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: listStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6:
                        System.out.println("Exiting application.");
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric choice.");
            } catch (SQLException e) {
                if ("23000".equals(e.getSQLState())
                        && e.getErrorCode() == 1062) {
                    System.out.println("Error: This email already exists.");
                } else {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        }
    }

    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be blank.");
        }
    }

    static int readNumber(String message, int min, int max) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine().trim());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println("Enter a value between "
                        + min + " and " + max + ".");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static Student readStudentDetails(int id) {
        String name = readText("Full name: ");
        String email = readText("Email: ");
        String phone = readText("Phone: ");
        int age = readNumber("Age (1-120): ", 1, 120);
        int courseId = readNumber("Course ID: ", 1, Integer.MAX_VALUE);

        return new Student(id, name, email, phone, age, courseId);
    }

    static void addStudent() throws SQLException {
        Student student = readStudentDetails(0);
        dao.addStudent(student);
    }

    static void listStudents() throws SQLException {
        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            displayStudent(s);
        }
    }

    static void searchStudent() throws SQLException {
        int id = readNumber("Enter student ID: ", 1, Integer.MAX_VALUE);
        Student s = dao.findById(id);

        if (s == null) {
            System.out.println("Student not found.");
        } else {
            displayStudent(s);
        }
    }

    static void updateStudent() throws SQLException {
        int id = readNumber("Enter student ID to update: ",
                1, Integer.MAX_VALUE);

        if (dao.findById(id) == null) {
            System.out.println("Student not found.");
            return;
        }

        Student student = readStudentDetails(id);

        if (dao.updateStudent(student)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void deleteStudent() throws SQLException {
        int id = readNumber("Enter student ID to delete: ",
                1, Integer.MAX_VALUE);

        if (dao.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void displayStudent(Student s) {
        System.out.println("------------------------------");
        System.out.println("Student ID: " + s.getStudentId());
        System.out.println("Name: " + s.getFullName());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Phone: " + s.getPhone());
        System.out.println("Age: " + s.getAge());
        System.out.println("Course ID: " + s.getCourseId());
    }
}
