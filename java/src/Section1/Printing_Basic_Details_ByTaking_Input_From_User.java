package Section1;

import java.util.Scanner;

public class Printing_Basic_Details_ByTaking_Input_From_User {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name");
		String name = sc.next();
		System.out.println("Enter your age");
		int age = sc.nextInt();
		System.out.println("Enter your company name");
		String companyName = sc.next();
		System.out.println("Enter your currentAddress");
		String currentAddress = sc.next();
		System.out.println("Enter your permanent address");
		String permanentAddress = sc.next();
		System.out.println("-------------------------");
		System.out.println(name);
		System.out.println(age);
		System.out.println(companyName);
		System.out.println(currentAddress);
		System.out.println(permanentAddress);
	}

}
