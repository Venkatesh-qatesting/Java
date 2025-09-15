
package Assignments;
import java.util.Scanner;

class SumOfDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a Integer number");
		int a = sc.nextInt();
		System.out.println(sumOfDigits(a));
	}

	public static int sumOfDigits(int a) {
		int sum = 0;
		while (a != 0) {
			int d = a % 10;
			sum = sum + d;
			a = a / 10;
		}
		return sum;
	}
}