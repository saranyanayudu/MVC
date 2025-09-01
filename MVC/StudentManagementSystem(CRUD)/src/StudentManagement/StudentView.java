package StudentManagement;
import java.util.*;

public class StudentView {
	private final Scanner sc=new Scanner(System.in);
	public Student createstudent() {
		Student student=new Student();
		System.out.println("--Create Student details--");
		System.out.println("Enter student name");
		student.setName(sc.nextLine());
		System.out.println("Enter student id: ");
		student.setId(sc.nextLine());
		System.out.println("Enter student age: ");
		student.setAge(sc.nextInt());
		sc.nextLine();
		return student;
	}
	public void displaystudents(List<Student>students) {
		System.out.println("\n=== Student List ===");
		for(Student student:students) {
		 System.out.println("Name: "+student.getName());
		 System.out.println("Age: "+student.getAge());
		 System.out.println("Id: "+student.getId());
		 System.out.println("--------------------");
		}
	}
}