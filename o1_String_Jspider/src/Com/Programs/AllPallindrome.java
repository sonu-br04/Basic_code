package Com.Programs;

public class AllPallindrome {
	public static void main(String[] args) {

		String s = "banana";

		for (int i = 0; i <= s.length() -1; i++) {

			for (int j = 1 + i; j < s.length(); j++) {

				if (isPallindrome(s, i, j)) {
					System.out.println(s.substring(i, j + 1));
				}
			}
		}
	}

	static boolean isPallindrome(String s, int start, int end) {

		while (start < end) {
			if (s.charAt(start) != s.charAt(end))
				return false;
			start++;
			end--;
		}
		return true;
	}
}
