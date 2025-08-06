import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choice;
        
        System.out.println("=== Student Record Management System ===");
        
        do {
            displayMenu();
            System.out.print("Enter your choice (1-5): ");
            choice = getValidChoice();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Thank you for using Student Record Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (choice != 5) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
            
        } while (choice != 5);
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("            MENU OPTIONS");
        System.out.println("=".repeat(50));
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("=".repeat(50));
    }
    
    private static int getValidChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        
        System.out.print("Enter Student ID: ");
        int id = getValidChoice();
        
        // Check if ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Student with ID " + id + " already exists!");
            return;
        }
        
        scanner.nextLine(); // Consume newline
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Student Marks: ");
        double marks = getValidMarks();
        
        Student newStudent = new Student(id, name, marks);
        students.add(newStudent);
        
        System.out.println("Student added successfully!");
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.println("Total Students: " + students.size());
        System.out.println("-".repeat(50));
        
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        
        if (students.isEmpty()) {
            System.out.println("No students to update!");
            return;
        }
        
        System.out.print("Enter Student ID to update: ");
        int id = getValidChoice();
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }
        
        System.out.println("Current student details: " + student);
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter new name (current: " + student.getName() + "): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            student.setName(newName);
        }
        
        System.out.print("Enter new marks (current: " + student.getMarks() + "): ");
        String marksInput = scanner.nextLine();
        if (!marksInput.trim().isEmpty()) {
            try {
                double newMarks = Double.parseDouble(marksInput);
                student.setMarks(newMarks);
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks format! Marks not updated.");
            }
        }
        
        System.out.println("Student updated successfully!");
    }
    
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        
        if (students.isEmpty()) {
            System.out.println("No students to delete!");
            return;
        }
        
        System.out.print("Enter Student ID to delete: ");
        int id = getValidChoice();
        
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }
        
        System.out.println("Student to delete: " + student);
        System.out.print("Are you sure you want to delete this student? (y/n): ");
        
        scanner.nextLine(); // Consume newline
        String confirm = scanner.nextLine().toLowerCase();
        
        if (confirm.equals("y") || confirm.equals("yes")) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
    
    private static double getValidMarks() {
        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid number for marks!");
            scanner.next();
        }
        return scanner.nextDouble();
    }
} 