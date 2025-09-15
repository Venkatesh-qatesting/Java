package Practice;

import java.util.Scanner;
class FactorialNo
{
public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter thje number to find factorial");
	int a = sc.nextInt();		
	int factorial=1;
	for (int i=1; i<=a; i++)
	{
	factorial = factorial*i;
	}
	System.out.println("Factorial of a number is : "+ factorial);
	}

}