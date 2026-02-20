package Com.Split_Method;

public class Reverse {
	public static void main(String[] args) {

		String s1 = "java is an oop lang";
	
		String[] arr = s1.trim().split("\\s+");

		int len = arr.length;
		String s2="";
	
		for (int i = len - 1; i >= 0; i--) {
			s2 = s2 + " " + arr[i];

		}
		System.out.println(s2);
	}
}
