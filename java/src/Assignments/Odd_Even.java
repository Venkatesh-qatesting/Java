
package Assignments;
import java.util.Scanner;

class Odd_Even {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter an number");
		int n = s.nextInt();
		int a = n;
		int c = 0;
		while (n != 0) {
			c++;
			n = n / 10;
		}
//if (n%10 )
//{
		System.out.println(" value of c is : " + a);
	}
}