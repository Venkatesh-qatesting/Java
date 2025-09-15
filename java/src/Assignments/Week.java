package Assignments;
import java.util.Scanner;

class Week {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find the days of a week");
		int a = sc.nextInt();
		switch (a) {
		case 1: {
			System.out.println("Monday is the day for entered number " + a);
		}
			break;
		case 2: {
			System.out.println("Tuesday  is the day for entered number " + a);
		}
			break;
		case 3: {
			System.out.println("Wednesday  is the day for entered number " + a);
		}
			break;
		case 4: {
			System.out.println("Thursday  is the day for entered number " + a);
		}
			break;
		case 5: {
			System.out.println("Friday  is the day for entered number " + a);
		}
			break;
		case 6: {
			System.out.println("Saturday  is the day for entered number " + a);
		}
			break;
		case 7: {
			System.out.println("Sunday  is the day for entered number " + a);
		}
			break;
		default: {
			System.out.println("Number you have entered doesn't match with any day " + a);
		}
		}
	}

}
