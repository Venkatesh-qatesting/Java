package Programs;
import java.util.Scanner;

class StrongNumber_Recursion {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a value");
		int a = sc.nextInt();
		System.out.println(sum(a) == fact(a) ? "Number. is Strong" : "Number. is not Strong");
	}

	public static int fact(int a) {
		if (a == 0) {
			return 1;
		}
		return a * fact(a - 1);
	}

	public static int sum(int a) {
		if (a == 0) {
			return 0;
		}
		return a % 10 + sum(a / 10);
	}
}