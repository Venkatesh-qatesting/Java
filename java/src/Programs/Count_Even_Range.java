package Programs;
import java.util.Scanner;

class Count_Even_Range {
	public static int countEven(int n, int m) {
		if (n < m) {
			return 0;
		}
		if (n % 2 == 0) {
			return 1 + countEven(n - 1, m);
		} else {
			return countEven(n - 1, m);
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter value of n");
		int n = sc.nextInt();
		System.out.println(" Enter value of m");
		int m = sc.nextInt();
		System.out.println(countEven(n, m));
	}
}