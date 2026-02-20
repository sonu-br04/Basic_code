package Com.RegEx_Program;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Gmail {

	public static void main(String[] args) {

		String exp = "[a-z0-9]+@gmail[.]com";
		String s = "sonu123@gmail.com";

		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);

		if (m.matches()) {
			System.out.println("Valid gmail");
		} else {
			System.out.println("Not Valid gmail");
		}

	}
}
