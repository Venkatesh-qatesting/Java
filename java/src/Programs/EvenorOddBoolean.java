package Programs;
import java.util.Scanner;

class EvenorOddBoolean {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int a = sc.nextInt();
		System.out.println("Enter b Number");
		int b = sc.nextInt();
		System.out.println(EvenOrOdd(a, b));
	}

	public static Boolean EvenOrOdd(int a, int b) {
		return a % 2 == 0 && b % 2 == 0;
	}

}