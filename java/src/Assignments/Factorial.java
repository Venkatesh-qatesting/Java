package Assignments;
import java.util.Scanner;

class Factorial_Range {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Starting value to find factorial no. in the range");
		int a = sc.nextInt();
		System.out.println("Enter the Ending value to find factorial no. in the range");
		int b = sc.nextInt();
		System.out.println("the factorials between the range of numbers " + a + " and " + b + " is as follows");
		for (int i = a; i <= b; i++) {
			int fact = 1;

			for (int j = 2; j <= i; j++) {
				fact = fact * i;
			}
			System.out.println("the factorials of the number " + i + "  is : " + fact);
		}
	}
}
