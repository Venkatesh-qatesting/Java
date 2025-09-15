package Assignments;
import java.util.Scanner;

class USDToINR {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the inr amount you want to convert to usd");
		double a = sc.nextDouble();
		System.out.println(convertToUSD(a));
	}

	public static double convertToUSD(double a) {
		double usd = 85;
		double inr = a / usd;
		return inr;
	}
}