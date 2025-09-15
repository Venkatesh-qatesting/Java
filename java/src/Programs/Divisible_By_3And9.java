package Programs;

import java.util.Scanner;

class Divisible_By_3And9 {
	public static void main(String[] args) {
		Scanner No = new Scanner(System.in);
		System.out.println("ENter a starting value to find the which no. is divisible by 3 and 9");
		int a = No.nextInt();
		System.out.println("ENter a Ending value to find the which no. is divisible by 3 and 9");
		int b = No.nextInt();
		for (int i = 1; i <= b; i++) {
			if (i % 3 == 0 && i % 9 == 0) {
				System.out.println("the following Numbers are divisible by 3 & 9 :" + i);
			}
		}
	}
}