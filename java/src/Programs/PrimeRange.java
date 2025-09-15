package Programs;
import java.util.Scanner;

class PrimeRange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter the Starting value");
		int s = sc.nextInt();
		System.out.println(" Enter the Ending value");
		int d = sc.nextInt();

		for (int i = s; i <= d; i++) {
			int count = 0;

			for (int a = 1; a <= i; a++) {
				if (i % a == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(i + " is a prime Number");
			}
		}

	}
}