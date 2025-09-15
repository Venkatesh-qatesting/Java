package Programs;
import java.util.Scanner;

class CountDigits_Recursion {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		System.out.println(countDigit(n));
	}

	public static int countDigit(int n) {
		if (n == 0) {
			return 0;
		}
		return 1 + countDigit(n / 10);
	}
}