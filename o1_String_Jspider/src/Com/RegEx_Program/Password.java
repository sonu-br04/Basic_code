package Com.RegEx_Program;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Password {
public static void main(String[] args) {
	
	String exp = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{4,6}";
	
	String s = "jSp@45";
	
	Pattern p = Pattern.compile(exp);
	Matcher m = p.matcher(s);

	if (m.matches()) {
		System.out.println("Valid Password");
	} else {
		System.out.println("Not Valid Pssword");
	}

}
}
