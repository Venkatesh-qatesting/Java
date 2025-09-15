package Practice;
import java.util.Scanner;
class Factorial_Range
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the starting number");
	int a = sc.nextInt();
	System.out.println("Enter the Ending number");
	int b = sc.nextInt();	
	for (int i =a; i<=b; i++)
		{
			int fact =1;
		{
			for (int j = 2; j<= i; j++)
			{
			fact = fact * j;
			}
		System.out.println("The Factorial number is : "+fact);
		}
		}
	}
}