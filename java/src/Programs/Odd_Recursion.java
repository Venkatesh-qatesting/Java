package Programs;
import java.util.Scanner;

class Odd_Recursion {
	public static void oddNo(int n) {
		if (n == 0) {
			return;
		}
		if (n % 2 == 1) {
			System.out.println("Odd Numbers are : " + n);
		}
		oddNo(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		oddNo(n);
	}
}