package Programs;
import java.util.Scanner;

class Blood_Donation {
	public static void main(String[] args) {
		Scanner blood = new Scanner(System.in);
		System.out.println("Enter your age ? ");
		int age = blood.nextInt();
		System.out.println("Enter your Weight ? ");
		double weight = blood.nextDouble();
		System.out.println("Enter when  did you donated your blood in integer format in months ?");
		int last_donated = blood.nextInt();
		if (age >= 18 && weight >= 55 && last_donated >= 3) {
			System.out.println(" you are eligible to donate the blood");
		} else {
			System.out.println(" you are not eligible to donate the blood");
		}
	}
}