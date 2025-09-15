package Programs;
import java.util.Scanner;

class SumOfDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		System.out.println(sumOfDigits(n));
	}

	public static int sumOfDigits(int n) {
		if (n == 0) {
			return 0;
		}
		return n + sumOfDigits(n - 1);
	}
}