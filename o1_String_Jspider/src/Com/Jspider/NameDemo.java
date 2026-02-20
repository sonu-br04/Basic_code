package Com.Jspider;

public class NameDemo {
	public static void main(String[] args) {

		String a = "Raju";

		for (int i = 0; i < a.length(); i++) {

			System.out.print(a.charAt(i));
		}
		System.out.println();
		String b = "raju";

		for (int j = b.length() - 1; j >= 0; j--) {

			System.out.print(b.charAt(j));

		}
	}
}
