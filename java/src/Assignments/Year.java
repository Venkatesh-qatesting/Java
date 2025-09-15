package Assignments;


import java.util.Scanner;

class Year {
	public static void main(String[] args) {
		Scanner year = new Scanner(System.in);
		System.out.println("Enter a integer Number to find the month");
		int a = year.nextInt();
		switch (a) {
		case 1: {
			System.out.println("January is the month of entered number" + a);
		}
			break;
		case 2: {
			System.out.println("February is the month of entered number " + a);
		}
			break;
		case 3: {
			System.out.println("March  is the month of entered number " + a);
		}
			break;
		case 4: {
			System.out.println("April  is the month of entered number " + a);
		}
			break;
		case 5: {
			System.out.println("May  is the month of entered number " + a);
		}
			break;
		case 6: {
			System.out.println("June  is the month of entered number " + a);
		}
			break;
		case 7: {
			System.out.println("July  is the month of entered number " + a);
		}
			break;
		case 8: {
			System.out.println("August  is the month of entered number " + a);
		}
			break;
		case 9: {
			System.out.println("September  is the month of entered number " + a);
		}
			break;
		case 10: {
			System.out.println("October  is the month of entered number " + a);
		}
			break;
		case 11: {
			System.out.println("November  is the month of entered number " + a);
		}
			break;
		case 12: {
			System.out.println("December  is the month of entered number " + a);
		}
			break;
		default: {
			System.out.println(a + " is not a valid value to find the Month in a year");
		}
		}
	}

}