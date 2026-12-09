package hash_maps;
import java.util.HashMap;

public class StudentMarks {

	public static void main(String[] args) {
		HashMap<String,Integer> students=new HashMap<>();
		students.put("Aryan",80);
		students.put("Aditya",85);
		students.put("Akash",90);
		
		System.out.println("Students:"+students);
		System.out.println("Aryan's Marks:"+students.get("Aryan"));
		
		students.put("Akash",95);
		students.remove("Aditya");
		
		System.out.println("Total Students:"+students.size());
        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
            
        }
		

	}

}
