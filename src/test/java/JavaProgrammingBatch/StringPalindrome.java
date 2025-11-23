package JavaProgrammingBatch;

public class StringPalindrome {

	public static boolean isPalindrome(String str1) {

		StringBuilder str = new StringBuilder(str1);

		StringBuilder str2 = str.reverse();

		if (str.equals(str2))
			return true;
		else
			return false;

	}
	
	public static void main(String[] args) {
		
		isPalindrome("Automation");
	}

}
