package Programs;
import java.util.Scanner;

class PrimeOrNot {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a number");
		int a = sc.nextInt();
		System.out.println(primeOrNot(a));
	}

	public static Boolean primeOrNot(int a) {
		int c = 0;
		for (int i = 1; i <= a; i++) {
			if (a % i == 0) {
				c++;
			}
		}
		if (c == 2) {
			return true;
		} else {
			return false;
		}
	}
}