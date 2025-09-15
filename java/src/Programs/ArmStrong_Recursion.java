package Programs;
import java.util.Scanner;

class ArmStrong_Recursion {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		System.out.println(sum(n, count(n)) == n ? n + "Number is ArmStrong" : n + "Number is not ArmStrong");
	}

	public static int count(int n) {
		if (n == 0) {
			return 0;
		}
		return 1 + count(n / 10);
	}

	public static int power(int b, int e) {
		if (e == 0) {
			return 1;
		}
		return b * power(b, e - 1);
	}

	public static int sum(int n, int count) {
		if (n == 0) {
			return 0;
		}
		return power(n % 10, count) + sum(n / 10, count);
	}
}