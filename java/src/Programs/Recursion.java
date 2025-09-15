package Programs;
import java.util.Scanner;

class Recursion {
	public static void printN_1(int n) {
		if (n == 0) {
			return;
		}
		System.out.println(n);
		printN_1(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		printN_1(n);
	}
}