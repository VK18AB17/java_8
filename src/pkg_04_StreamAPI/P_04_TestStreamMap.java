package pkg_04_StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class P_04_TestStreamMap {

	public static void main(String[] args) {
		List<Integer> lst = Arrays.asList(1,2,3,4,5,6);
		
		/*
		     Stream<Integer> squares= lst
		                              .stream()
		                              .map(num ->num*num);
		squares.forEach(System.out::println);
		*/
		
		//OR
		
		System.out.println("--------- Square of numbers --------");
	            lst
                   .stream()
                   .map(num ->num*num)
                   .forEach(System.out::println);
		System.out.println("\n---------------- capital the names starts with V-------------------");
		List<String> cricketers = Arrays.asList("Virat","ABD","Dhoni","Rohit","Vihari","Venkatesh Prasad");
		
		cricketers
		        .stream()
		        .filter(player -> player.startsWith("V"))
		        .map(player -> player.toUpperCase())
		        .forEach(System.out::println);

	}

}
