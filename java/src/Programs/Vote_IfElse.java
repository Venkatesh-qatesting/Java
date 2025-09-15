package Programs;
import java.util.Scanner;

class Vote_IfElse {
	public static void main(String[] args) {
		Scanner vote = new Scanner(System.in);
		System.out.println("Enter your Name");
		String name = vote.next();
		System.out.println("Enter your age");
		int age = vote.nextInt();
		if (age >= 18) {
			System.out.println(name + " You are eligible to Vote");
		} else {
			System.out.println(name + " You are not eligible to vote");
		}
		System.out.println(name + " Thank you for appearing in the election");
	}
}