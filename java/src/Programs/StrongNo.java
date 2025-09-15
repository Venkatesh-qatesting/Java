package Programs;
import java.util.Scanner;

class StrongNo {
	public static void main(String[] args) {
		Scanner ip = new Scanner(System.in);
		System.out.println("Enter the n value");
		int a = ip.nextInt();
		int copy = a;
		int sum = 0;
		while (a != 0) {
			int d = a % 10;
			int fact = 1;
			for (int i = 1; i <= d; i++) {
				fact = fact * i;
			}
			sum = sum + fact;
			a = a / 10;
		}
		if (sum == copy) {
			System.out.println("Number is strong");
		} else {
			System.out.println("Number is not strong");
		}
	}
}