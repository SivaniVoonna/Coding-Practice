// Palindrome numbers are the numbers that are equal to their reverse

public class Palindrome_Number {

	public static boolean isPalindrome(Integer input) {
		int reverse =0;
		int temp=input;

		while (temp>0)
		{
			int x=temp%10;
			reverse=reverse*10+x;
			temp=temp/10;
		}

		return input == reverse;


	}


	public static void main(String[] args) {

		System.out.println(isPalindrome(123));    // false
		System.out.println(isPalindrome(515));  // true
		System.out.println(isPalindrome(111));    // true
	}
}