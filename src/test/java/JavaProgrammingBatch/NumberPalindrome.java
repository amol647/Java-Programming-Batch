package JavaProgrammingBatch;

public class NumberPalindrome {

	public static int reverse(int num)
	{
		int revNum = 0;
		
		while(num !=0)
		{
			int last = num % 10;
			revNum = revNum * 10 + last;
			num = num / 10;
		}
		
		return revNum;
	}


	public static void main(String[] args) {

		int originalNum = 451;
		
		int rev = reverse(originalNum);
		
		if(originalNum == rev)
			System.out.println("Palindrome");
		else
			System.out.println("Not a Palindrome");
		
	}

}
