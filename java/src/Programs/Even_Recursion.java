package Programs;
import java.util.Scanner;

class Even_Recursion {
	public static void evenNo(int n) {
		if (n == 0) {
			return;
		}
		if (n % 2 == 0) {
			System.out.println("Even Numbers are : " + n);
		}
		evenNo(n - 1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value");
		int n = sc.nextInt();
		evenNo(n);
	}
}