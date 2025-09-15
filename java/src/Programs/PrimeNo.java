package Programs;
import java.util.Scanner;

class PrimeNo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. to find prime or not");
		int a = sc.nextInt();
		int count = 0;
		for (int i = 1; i <= a; i++) {
			if (a % i == 0) {
				count++;
			}
		}
		System.out.println(count == 2 ? " " + a + " is a prime NO. " : " " + a + " is not a prime No.");
	}
}