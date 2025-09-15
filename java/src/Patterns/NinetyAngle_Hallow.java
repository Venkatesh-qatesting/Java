package Patterns;
import java.util.Scanner;

class NinetyAngle_Hallow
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
	if (r+c == n+1 || c ==1 || r == 1)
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