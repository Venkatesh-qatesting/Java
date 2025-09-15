package Programs;
import java.util.Scanner;

class CountOfDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value pf n");
		int n = sc.nextInt();
		int count = 0;
		do {
			count++;
			n = n / 10;
		} while (n != 0);
		System.out.println("Count of digits is " + count);

	}
}