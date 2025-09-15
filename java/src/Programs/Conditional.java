package Programs;
import java.util.Scanner;

class Conditional {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value of 'a' to find largest number among 4 numbers");
		int a = sc.nextInt();
		System.out.println("Enter Value of 'b' to find largest number among 4 numbers");
		int b = sc.nextInt();
		System.out.println("Enter Value of 'c' to find largest number among 4 numbers");
		int c = sc.nextInt();
		System.out.println("Enter Value of 'd' to find largest number among 4 numbers");
		int d = sc.nextInt();
		// int a=20,b=30, c=10,d=25;
		String res = a > b && a > c && a > d ? "a is greater"
				: b > c && b > d ? "b is greater" : c > d ? "C is greater" : "d is greater";
		System.out.println(res);
	}
}
