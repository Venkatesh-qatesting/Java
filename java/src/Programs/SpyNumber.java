package Programs;
import java.util.Scanner;

class SpyNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find Spy or not");
		int n = sc.nextInt();
		int sod = 0;
		int pod = 1;
		while (n != 0) {
			int Rem = n % 10;
			sod = sod + Rem;
			pod = pod * Rem;
			n = n / 10;
		}
		System.out.println(pod == sod ? "it is a spy number" : "it is not a spy number");
	}
}