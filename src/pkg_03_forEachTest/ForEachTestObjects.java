package pkg_03_forEachTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Customer{
	int id;
	String name;
	int age;
	
	public Customer(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
	
}
public class ForEachTestObjects {

	public static void main(String[] args) {
//		List<Customer> lst=new ArrayList<Customer>();
		
		List<Customer> lst = Arrays.asList(new Customer(3, "Sandesh", 28),new Customer(1, "Nehru", 23),new Customer(5, "Abhilash", 35));
       
		System.out.println(" ============== enhance for ================");
		lst.forEach(e->System.out.println(e));
		
		System.out.println("=========== method reference =================");
		lst.forEach(System.out::println);
	}

}
