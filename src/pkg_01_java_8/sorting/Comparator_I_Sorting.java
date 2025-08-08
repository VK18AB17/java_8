package pkg_01_java_8.sorting;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {
	int sid;
	String sname;
	int marks;
	
	public Student( int sid, String sname,int marks) {
		super();
		this.sname = sname;
		this.sid = sid;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", marks=" + marks + "]";
	}
}


class NameComparator implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return o1.sname.compareTo(o2.sname);
	}
	
}
public class Comparator_I_Sorting {

	public static void main(String[] args) {
		
		List<Student> lst=Arrays.asList(new Student(1, "F", 420),
				                        new Student(4, "B", 120),
				                        new Student(2, "K", 120));
		Collections.sort(lst, new NameComparator());
		lst.forEach(System.out::println);
		

	}

}
