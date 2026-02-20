package Com.Programs;

public class Count {
	public static void main(String[] args) {

		String s1 = "developer";

		int n = s1.length() - s1.replace("e", " ").length();
		System.out.println(n);
	}
}
