package pkg_01_java_8.sorting;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Employee{
	int eid;
	String name;
	int salary;

	public Employee(int eid, String name, int salary) {
		super();
		this.eid = eid;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", salary=" + salary + "]";
	}
	
}



public class Comparator_I_Lambda {

	public static void main(String[] args) {
		List<Employee> emps=Arrays.asList(new Employee(1, "F", 420),
                new Employee(4, "B", 120),
                new Employee(2, "K", 120));
		
      Collections.sort(emps,(u1,u2)->u1.name.compareTo(u2.name));
      emps.forEach((emp)->System.out.println(emp));

	}

}
