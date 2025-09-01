package StudentManagement;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Studentcontroller controller = new Studentcontroller();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("--Student Management System--");
            System.out.println("1. Create Student");
            System.out.println("2. View Student");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    controller.createStudent();
                    break;
                case 2:
                    controller.displayStudents();
                    break;
                case 3:
                    System.out.println("Exiting application");
                    System.exit(0); 
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }  
        }  
    }  
}  