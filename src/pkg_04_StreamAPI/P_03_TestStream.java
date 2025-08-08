package pkg_04_StreamAPI;

import java.util.Arrays;
import java.util.List;

class Employee{
	int eid;
	String name;
	String position;
	
	public Employee(int eid, String name, String position) {
		super();
		this.eid = eid;
		this.name = name;
		this.position = position;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", position=" + position + "]";
	}
	
	
	
}
public class P_03_TestStream {

	public static void main(String[] args) {

		List<Employee> employees = Arrays.asList(new Employee(3, "Sandesh", "developer"),
				                                 new Employee(5, "Naveen", "CEO"),
				                                 new Employee(2, "Nehru", "developer"),
				                                 new Employee(1, "Chethan", "Sales"),
				                                 new Employee(7, "Sumanth", "Sales"),
				                                 new Employee(9, "Dinesh", "Manager"),
				                                 new Employee(10, "Prateeksha", "Developer")
				                                 );
		System.out.println("----------------- Developers details ---------");
		List<Employee> developers = employees
				                      .stream()
				                      .filter(developer->(developer.position.equalsIgnoreCase("developer")))
				                      .toList();
		developers.forEach(System.out::println);
		
		System.out.println("\n---------------- Name starts with N -----------------");
		List<Employee> nameStartsWiths = employees
				                                .stream()
				                                .filter(emp -> (emp.name.startsWith("N")))
				                                .toList();
		nameStartsWiths.forEach(System.out::println);
	}

}
