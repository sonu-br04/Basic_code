package Com.Programs;

public class Demo {
	public static void main(String[] args) {

		String s = "developer";

		for (int i = 0; i < s.length(); i++) {
			System.out.println(s.charAt(i));
		}

		System.out.println("----");

		char[] a = s.toCharArray();
		for (char c : a) {

			System.out.println(c);
		}
	}
}
