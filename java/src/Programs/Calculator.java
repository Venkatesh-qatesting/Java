package Programs;
import java.util.Scanner;

class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter A value");
		int a = sc.nextInt();
		System.out.println(" Enter B value");
		int b = sc.nextInt();
		System.out.println(" Enter  value 1 to perform the Addition operation");
		System.out.println(" Enter  value 2 to perform the Substraction operation");
		System.out.println(" Enter  value 3 to perform the Multiplication operation");
		System.out.println(" Enter  value 4 to perform the Division operation");
		System.out.println(" Enter  value 5 to perform the Modulus operation");

		System.out.println(" Enter a value to perform the operation");
		int option = sc.nextInt();
		switch (option) {
		case 1: {
			System.out.println(a + b);
		}
			break;
		case 2: {
			System.out.println(a - b);
		}
			break;
		case 3: {
			System.out.println(a * b);
		}
			break;
		case 4: {
			System.out.println(a / b);
		}
			break;
		case 5: {
			System.out.println(a % b);
		}
			break;
		default: {
			System.out.println("Invalid input to perform operation");
		}
		}
	}
}