package Programs;
import java.util.Scanner;

class Calculator1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value");
		int a = sc.nextInt();
		System.out.println("Enter b value");
		int b = sc.nextInt();
		System.out.println("Addition of " + a + " and " + b + " : " + add(a, b));
		System.out.println("Subtraction of " + a + " and " + b + " : " + sub(a, b));
		System.out.println("Multiplication of " + a + " and " + b + " : " + mul(a, b));
		System.out.println("Division of " + a + " and " + b + " : " + div(a, b));
		System.out.println("Modulus of " + a + " and " + b + " : " + mod(a, b));

	}

	public static int add(int a, int b) {
		int c = a + b;
		return c;
	}

	public static int sub(int a, int b) {
		int c = a - b;
		return c;
	}

	public static int mul(int a, int b) {
		int c = a * b;
		return c;
	}

	public static int div(int a, int b) {
		int c = a / b;
		return c;
	}

	public static int mod(int a, int b) {
		int c = a % b;
		return c;
	}
}