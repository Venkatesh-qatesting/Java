package Programs;
import java.util.Scanner;

class Factorial_Recursion {
	public static int fact(int a) {
		if (a == 0) {
			return 1;
		}
		return a * fact(a - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value to find factorial");
		int a = sc.nextInt();
		System.out.println(fact(a));
	}
}