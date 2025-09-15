package Programs;
import java.util.Scanner;

class Even_Range_Recursion {
	public static void evenRange(int m, int n) {
		if (m == n) {
			return;
		}
		if (m % 2 == 0) {
			System.out.println(m);
		}
		evenRange(m + 1, n);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of m and n? where m value should be less than n");
		int m = sc.nextInt();
		int n = sc.nextInt();
		evenRange(m, n);
	}
}