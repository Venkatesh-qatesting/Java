package Patterns;
//Execute in Command Promopt
import java.util.Scanner;

class Hallow_Square
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n Value");
	int n = sc.nextInt();
	for(int r=1; r<=n; r++)
	{
	for(int c=1; c<=n; c++)
	{
	if (r==1 || c==1 || r == n || c == n)
	{
	System.out.print("*");
	}
	else 
	{
	System.out.print(" ");
	}
	}
	System.out.println();
	}
	}
}