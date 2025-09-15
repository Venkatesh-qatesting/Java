package Programs;
import java.util.Scanner;

class Cha {
	public static void main(String[] args) {
		Scanner cha = new Scanner(System.in);
		System.out.println("Enter a string to find the character with index value");
		char ch = cha.next().charAt(0);
		System.out.println(ch);
	}
}
