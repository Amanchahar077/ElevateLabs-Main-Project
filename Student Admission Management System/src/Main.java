// You are using Java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdmissionSystem system = new AdmissionSystem();
        int choice;

        do {
            System.out.println("\n===== College Admission System =====");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course");
            System.out.println("3. Generate Admission List");
            System.out.println("4. View Admission Results");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter marks: ");
                    float marks = sc.nextFloat();
                    sc.nextLine();
                    System.out.print("Enter course applied: ");
                    String course = sc.nextLine();
                    system.registerStudent(new Student(name, email, marks, course));
                }
                case 2 -> {
                    System.out.print("Enter course name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter cutoff marks: ");
                    float cutoff = sc.nextFloat();
                    system.addCourse(new Course(cname, cutoff));
                }
                case 3 -> system.generateAdmissionList();
                case 4 -> system.showApplications();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        sc.close();
    }
}
