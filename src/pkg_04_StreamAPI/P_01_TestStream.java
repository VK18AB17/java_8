package pkg_04_StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class P_01_TestStream {

	public static void main(String[] args) {
        //Stream: flow of data
		List<Integer> lst=Arrays.asList(1,2,3,4,5,6);
		
		Stream<Integer> stream = lst.stream();
		
//		stream.forEach(System.out::println);
		
//		display only even[Method chaining]
		stream
		      .filter(i->(i%2==0))
		      .forEach(e->System.out.println(e));
		
		
//		Create a new obj and use
		List<Integer> lst2 = lst.stream()
				                .filter(i->(i%2!=0))
				                .toList();
		
		lst2.forEach(System.out::println);
	}

}
