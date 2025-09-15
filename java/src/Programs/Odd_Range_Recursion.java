package Programs;
import java.util.Scanner;

class Odd_Range_Recursion {
	public static int oddRange(int n, int m) {
		if (n == m) {
			return 0;
		}
		if (n % 2 == 1) {
			System.out.println(n);
		}
		oddRange(n - 1, m);
		return n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of n greater than m");
		int n = sc.nextInt();
		System.out.println("Enter value of m less than n");
		int m = sc.nextInt();
		oddRange(n, m);
	}
}