package Assignments;
import java.util.Scanner;

class FirstDigitOddOrEven {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n = sc.nextInt();
		while (n >= 10) {
			n = n / 10;
		}
		if (n % 2 == 0) {
			System.out.println("The first digit is even.");
		} else {
			System.out.println("The first digit is odd.");
		}
	}
}
