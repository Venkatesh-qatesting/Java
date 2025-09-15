package Programs;
import java.util.Scanner;

class SumOfDigits_Recursion {
	public static int sumOfDigits(int a) {
		if (a == 0) {
			return 0;
		}
		return a % 10 + sumOfDigits(a / 10);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value");
		int a = sc.nextInt();
		System.out.println(sumOfDigits(a));
	}
}