package Programs;
import java.util.Scanner;

class EveryDigit_Recursion_FromFirst {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		everyDigit(a);
	}

	public static void everyDigit(int a) {
		if (a == 0) {
			return;
		}
		everyDigit(a / 10);
		System.out.println(a % 10);
	}
}