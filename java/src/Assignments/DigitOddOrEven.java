package Assignments;

import java.util.Scanner;

class DigitOddOrEven {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		while (n != 0) {
			if (n % 10 == n) {
				System.out.println(n);
			}
			System.out.println(n % 2 == 0 ? "Number is even" : "numebr is odd");
			n = n / 10;
		}
	}
}

// Execute using Reverse of string method
/*
 * if (n%2 == 0) { System.out.println("The first digit is even."); } else {
 * System.out.println("The first digit is odd."); } } }
 */