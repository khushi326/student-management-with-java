import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            System.out.print("Enter your choice (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    updateStudent();
                    break;
                case "3":
                    deleteStudent();
                    break;
                case "4":
                    searchStudent();
                    break;
                case "5":
                    viewAllStudents();
                    break;
                case "6":
                    System.out.println("\n==================================================");
                    System.out.println("   Thank you for using Student Management System! ");
                    System.out.println("==================================================");
                    System.exit(0);
                default:
                    System.out.println("\n[ERROR] Invalid choice. Please enter a number between 1 and 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=============================================");
        System.out.println("         STUDENT MANAGEMENT SYSTEM           ");
        System.out.println("=============================================");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student Details");
        System.out.println("3. Delete Student");
        System.out.println("4. Search Student");
        System.out.println("5. View All Students");
        System.out.println("6. Exit");
        System.out.println("=============================================");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("[ERROR] Name cannot be empty.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("[ERROR] Email cannot be empty.");
            return;
        }

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("[ERROR] Course cannot be empty.");
            return;
        }

        System.out.print("Enter Grade (e.g., A, B, C, etc.): ");
        String grade = scanner.nextLine().trim();

        Student student = new Student(name, email, course, grade);
        boolean success = studentDAO.addStudent(student);

        if (success) {
            System.out.println("\n[SUCCESS] Student registered successfully!");
        } else {
            System.out.println("\n[ERROR] Failed to add student. The email might already be registered.");
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student Details ---");
        System.out.print("Enter Student ID to update: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid ID format.");
            return;
        }

        Student existingStudent = studentDAO.searchStudentById(id);
        if (existingStudent == null) {
            System.out.println("[ERROR] Student with ID " + id + " not found.");
            return;
        }

        System.out.println("\nCurrent Details:");
        System.out.println(existingStudent);
        System.out.println("\nEnter new details (leave blank to keep current value):");

        System.out.print("Enter Name [" + existingStudent.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = existingStudent.getName();
        }

        System.out.print("Enter Email [" + existingStudent.getEmail() + "]: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            email = existingStudent.getEmail();
        }

        System.out.print("Enter Course [" + existingStudent.getCourse() + "]: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            course = existingStudent.getCourse();
        }

        System.out.print("Enter Grade [" + existingStudent.getGrade() + "]: ");
        String grade = scanner.nextLine().trim();
        if (grade.isEmpty()) {
            grade = existingStudent.getGrade();
        }

        Student updatedStudent = new Student(id, name, email, course, grade);
        boolean success = studentDAO.updateStudent(updatedStudent);

        if (success) {
            System.out.println("\n[SUCCESS] Student details updated successfully!");
        } else {
            System.out.println("\n[ERROR] Failed to update student details.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter Student ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid ID format.");
            return;
        }

        Student student = studentDAO.searchStudentById(id);
        if (student == null) {
            System.out.println("[ERROR] Student with ID " + id + " not found.");
            return;
        }

        System.out.println("\nStudent Found:");
        System.out.println(student);
        System.out.print("Are you sure you want to delete this student? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            boolean success = studentDAO.deleteStudent(id);
            if (success) {
                System.out.println("\n[SUCCESS] Student record deleted successfully!");
            } else {
                System.out.println("\n[ERROR] Failed to delete student record.");
            }
        } else {
            System.out.println("\n[INFO] Deletion cancelled.");
        }
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter choice (1-2): ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
            System.out.print("Enter Student ID: ");
            int id;
            try {
                id = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid ID format.");
                return;
            }
            Student student = studentDAO.searchStudentById(id);
            if (student != null) {
                System.out.println("\n[RESULT] Student Found:");
                System.out.println(student);
            } else {
                System.out.println("\n[INFO] No student found with ID " + id);
            }
        } else if (choice.equals("2")) {
            System.out.print("Enter part of Student Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("[ERROR] Name search query cannot be empty.");
                return;
            }
            List<Student> students = studentDAO.searchStudentsByName(name);
            if (!students.isEmpty()) {
                System.out.println("\n[RESULT] Found " + students.size() + " student(s):");
                for (Student s : students) {
                    System.out.println(s);
                }
            } else {
                System.out.println("\n[INFO] No student found matching \"" + name + "\"");
            }
        } else {
            System.out.println("[ERROR] Invalid option.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- View All Students ---");
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
        } else {
            System.out.println("---------------------------------------------------------------------------------------");
            System.out.printf("%-5s | %-20s | %-25s | %-20s | %-5s\n", "ID", "Name", "Email", "Course", "Grade");
            System.out.println("---------------------------------------------------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-5d | %-20s | %-25s | %-20s | %-5s\n", 
                        s.getId(), s.getName(), s.getEmail(), s.getCourse(), s.getGrade());
            }
            System.out.println("---------------------------------------------------------------------------------------");
        }
    }
}
