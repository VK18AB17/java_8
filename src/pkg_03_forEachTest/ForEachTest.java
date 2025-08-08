package pkg_03_forEachTest;

import java.util.Arrays;
import java.util.List;

public class ForEachTest {

	public static void main(String[] args) {
		List<String> lst = Arrays.asList("KGF","Kantara","Kaatera","Max");
		
		System.out.println("============== enhanced for ===============");
		for(String s:lst) {
			System.out.println(s);
		}
		
		System.out.println("=============== Lambda ==============");
		lst.forEach(e->System.out.println(e));
		
		System.out.println("=============== Method reference ==============");
		lst.forEach(System.out::println);

	}

}
