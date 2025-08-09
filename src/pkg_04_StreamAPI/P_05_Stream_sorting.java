package pkg_04_StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
//Hello
class Emp{
	private int eid;
	private String name;
	private String dept;
	
	public Emp(int eid, String name, String dept) {
		super();
		this.eid = eid;
		this.name = name;
		this.dept = dept;
	}
	
	
	
	public int getEid() {
		return eid;
	}



	public String getName() {
		return name;
	}



	public String getDept() {
		return dept;
	}



	public void setEid(int eid) {
		this.eid = eid;
	}



	public void setName(String name) {
		this.name = name;
	}



	public void setDept(String dept) {
		this.dept = dept;
	}



	@Override
	public String toString() {
		return "Emp [eid=" + eid + ", name=" + name + ", dept=" + dept + "]";
	}
	
	
	
	
}
public class P_05_Stream_sorting {

	public static void main(String[] args) {
		List<Emp> emps = Arrays.asList(new Emp(3, "Sandesh", "developer"),
                new Emp(5, "Naveen", "CEO"),
                new Emp(2, "Nehru", "developer"),
                new Emp(1, "Chethan", "Sales"),
                new Emp(7, "Sumanth", "Sales"),
                new Emp(9, "Dinesh", "Manager"),
                new Emp(10, "Prateeksha", "Developer")
                );
		
		emps.stream()
		            .filter(e->e.getDept().equalsIgnoreCase("developer"))
		            .forEach(System.out::println);
		
//		System.out.println("----------- After sorting ---------------");
//		emps.stream()
//                  .sorted(Comparator.comparing(e->e.getName()))
//                  .forEach(System.out::println);
		
		
		System.out.println("------------- After sort ----------------");
		 System.out.println("All employees sorted by name:");
	        emps.stream()
	            .sorted(Comparator.comparing(Emp::getName))  // ✅ Using method reference
	            .forEach(System.out::println);
	        
	        System.out.println("----------------- All employees sorted by name reverse: --------------------");
	        emps.stream()
	            .sorted(Comparator.comparing(Emp::getName).reversed())  // ✅ Using method reference
	            .forEach(System.out::println);
	        
	        
	        System.out.println("---------------------Not sorted [stream didnt alter original----------------");
	        emps.forEach(System.out::println);
	        
	        System.out.println("---------------------To sort/ alter original----------------");
//	        emps.sort(Comparator.comparing(e->e.getName()));
	        
	        //OR
	        
	        emps.sort(Comparator.comparing(Emp::getName));
	        
	        emps.forEach(System.out::println);
	       
		

	        System.out.println("\n ------------ Flat map --------------------");
	        List<String> developers=Arrays.asList("Sandesh","Naveen","Ravi","Nehru","Sharath","Rahul","Rakshith","Shashank");
	        List<String> testers=Arrays.asList("Rajesh","Nithish","Tirumal","Shalini","Neha","Saad","Vinay","Vaishnavi","Vinay");
	        
	       List<List<String>> allEmps = Arrays.asList(developers,testers);
	       System.out.println(allEmps);
	       
	       List<String> elist=allEmps
	    		                 .stream()
	    		                 .flatMap(List::stream)
	    		                 .toList();
	       
	       System.out.println(elist);
	       
//	       Remove duplicates
	       
	       System.out.println("------ distinct: avoid duplicates -------");
	       testers.stream()
	                     .distinct()
	                     .forEach(System.out::println);
	       
	       System.out.println("--------------- max ------------------");
	       Emp MaxEmp=emps.stream()
	    		   .max(Comparator.comparing(Emp::getEid)).orElseThrow();
	       System.out.println("emp with max id:"+MaxEmp);
	       
	       System.out.println("--------------- min ------------------");
	       Emp minEmp=emps.stream()
	    		   .min(Comparator.comparing(Emp::getEid)).orElseThrow();
	       System.out.println("emp with min id:"+minEmp);
	       
	       
	       System.out.println(" -------------- second highest --------------");
	       emps.stream()
	       .sorted(Comparator.comparing(Emp::getEid).reversed()).skip(1).limit(1).forEach(System.out::println);
	}

}
