package Assignments;
import java.util.Scanner;

class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a value");
		int a = sc.nextInt();
		System.out.println(isPalindrome(a));
	}

	public static Boolean isPalindrome(int a) {
		int n = a;
		int rev = 0;
		for (; a != 0;) {
			int b = a % 10;
			rev = rev * 10 + b;
			a = a / 10;
		}
		if (n == rev) {
			System.out.println("it is Palindrome");
			return true;
		} else {
			System.out.println("it is not a Palindrome");
			return false;
		}
	}
}