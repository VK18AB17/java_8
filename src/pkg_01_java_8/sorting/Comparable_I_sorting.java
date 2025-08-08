package pkg_01_java_8.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class User implements Comparable<User>{
	int id;
    String name;
    int age;

    public User(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age;
    }

    
    //To add sorting
	@Override
	public int compareTo(User o) {
		
		return this.name.compareTo(o.name);
	}
}
public class Comparable_I_sorting {

	public static void main(String[] args) {
		 List<User> users = new ArrayList<>();
		  users.add(new User(1, "Sandesh", 30));
	        users.add(new User(3, "Ravi", 26));
	        users.add(new User(2, "Nehru", 23));
	        
	        Collections.sort(users);
	        
	        for (User u : users) {
	            System.out.println(u);
	        }

	}

}
