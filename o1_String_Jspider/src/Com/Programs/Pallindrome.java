package Com.Programs;

public class Pallindrome {
	public static void main(String[] args) {

		System.out.println(isPallindrome("madam"));
	}

	static boolean isPallindrome(String s) {

		char[] a = s.toCharArray();

		int i = 0;
		int j = a.length - 1;

		while (i < j) {

			if (a[i] != a[j])return false;
			i++;
			j--;
		}
		return true;
	}

}