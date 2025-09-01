package StudentManagement;
import java.util.*;

public class Studentcontroller {
	List<Student> students;
	StudentView studentView;
	public Studentcontroller() {
		students=new ArrayList<>();
		studentView=new StudentView();
	}
	public void addStudent(Student student) {
		students.add(student);
	}
	public void displayStudents() {
		studentView.displaystudents(students);
	}
	public void createStudent() {
		Student student=studentView.createstudent();
		addStudent(student);
		System.out.println("Student added successfully!");
	}

}
