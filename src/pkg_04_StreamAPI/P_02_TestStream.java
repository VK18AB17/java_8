package pkg_04_StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

class Student{
	int id;
	String name;
	int marks;
	
	public Student(int id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
}
public class P_02_TestStream {

	public static void main(String[] args) {
		List<Student> students=Arrays.asList(new Student(1,"Prajwal",569),new Student(3, "Sharath", 600));
		
		Stream<Student> stream = students.stream();
		
		List<Student> studeWithMarksMoreThan570=stream
				                                .filter(student->(student.marks>570))
				                                .toList();
		studeWithMarksMoreThan570.forEach(System.out::println);
		
		

	}

}
