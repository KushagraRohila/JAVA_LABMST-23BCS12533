import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Student studentList = new Student();
            int choice = 0;

            do {
                System.out.println("\nStudent Management System");
                System.out.println("Add Student");
                System.out.println("Remove Student");
                System.out.println("Display Students");
                System.out.println("Exit");
                System.out.print("Enter your choice (1-4): ");

                try {
                    if (scanner.hasNextInt()) {
                        choice = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        switch (choice) {
                            case 1:
                                System.out.print("Enter student name to add: ");
                                String nameToAdd = scanner.nextLine().trim();
                                if (!nameToAdd.isEmpty()) {
                                    studentList.addStudent(nameToAdd);
                                    System.out.println("Student added successfully!");
                                } else {
                                    System.out.println("Name cannot be empty!");
                                }
                                break;

                            case 2:
                                System.out.print("Enter student name to remove: ");
                                String nameToRemove = scanner.nextLine().trim();
                                if (!nameToRemove.isEmpty()) {
                                    try {
                                        studentList.removeStudent(nameToRemove);
                                        System.out.println("Student removed successfully!");
                                    } catch (EmptyListException e) {
                                        System.out.println("Error: " + e.getMessage());
                                    }
                                } else {
                                    System.out.println("Name cannot be empty!");
                                }
                                break;

                            case 3:
                                try {
                                    studentList.displayStudents();
                                } catch (EmptyListException e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;

                            case 4:
                                System.out.println("Goodbye!");
                                break;

                            default:
                                System.out.println("Please enter a number between 1 and 4");
                                break;
                        }
                    } else {
                        System.out.println("Please enter a valid number");
                        scanner.nextLine(); 
                    }
                } catch (Exception e) {
                    System.out.println("An error occurred: " + e.getMessage());
                    scanner.nextLine();
                }
            } while (choice != 4);
        }
    }
}

