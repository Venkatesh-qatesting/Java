package Programs;
import java.util.Scanner;

class Numbers_Recursion {
	public static void print1_N(int n) {
		if (n == 0) {
			return;
		}

		print1_N(n - 1);
		System.out.println(n);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		print1_N(n);
	}
}