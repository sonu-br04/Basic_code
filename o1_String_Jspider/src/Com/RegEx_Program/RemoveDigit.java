package Com.RegEx_Program;

public class RemoveDigit {
	public static void main(String[] args) {
		String s = "java 123 is very 43 easy";
		String r = s.replaceAll("[0-9]", "");
		System.out.println(r);
	}

}
