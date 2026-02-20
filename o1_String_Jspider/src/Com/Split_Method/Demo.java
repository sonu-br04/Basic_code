package Com.Split_Method;

public class Demo {
public static void main(String[] args) {
	
	String s1 = "java is an oop lang";
	
	String [] arr = s1.split(" ");
	for(String s : arr) {
		System.out.println(s);
	}
}
}
