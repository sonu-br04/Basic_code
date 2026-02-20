package Com.Jspider;

public class SubStringDemo {
	public static void main(String[] args) {

		String a = "java developer";

		System.out.println(a.substring(9));

		System.out.println(a.substring(5, 10));

		String b = "Raja";

		String c = "Ram";

		String d = "raja";

		System.out.println(b.equals(c));

		System.out.println(b.equals(d));

		System.out.println(b.equalsIgnoreCase(d));

		System.out.println(b.equalsIgnoreCase(c));

	}
}
