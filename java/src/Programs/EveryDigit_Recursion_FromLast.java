package Programs;
import java.util.Scanner;

class EveryDigit_Recursion_FromLast {
	public static void everyDigit(int n) {
		if (n == 0) {
			return;
		}
		System.out.println(n % 10);
		n = n / 10;
		everyDigit(n);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		everyDigit(a);
	}
}