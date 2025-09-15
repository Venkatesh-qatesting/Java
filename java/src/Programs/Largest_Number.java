package Programs;
import java.util.Scanner;

class Largest_Number {
	public static void main(String[] args) {
		Scanner largest = new Scanner(System.in);
		System.out.println("Enter 1st integer number to store in a");
		int a = largest.nextInt();
		System.out.println("Enter 2nd integer number to store in b");
		int b = largest.nextInt();
		System.out.println("Enter 3rd integer number to store in c");
		int c = largest.nextInt();
		System.out.println("Enter 4th integer number to store in d");
		int d = largest.nextInt();
		if (a > b && a > c && a > d) {
			System.out.println("Value of a : " + a + " is the largest number");
		} else if (b > c && b > d) {
			System.out.println("Value of b : " + b + " is the largest number");
		} else if (c > d) {
			System.out.println("Value of c : " + c + " is the largest number");
		} else if (a == b && a == c && a == d) {
			System.out.println("Value of a,b,c,d is same there is no larger number ");
		} else {
			System.out.println("Value of d : " + d + " is the largest number");
		}
		System.out.println("Code executed successfully");
	}
}