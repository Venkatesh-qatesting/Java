package Patterns;
import java.util.Scanner;
class Left_Triangle
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
		for(int r = 1; r<=n*2-1;r++)
		{
			for(int c = 1; c<=n;c++)
			{
			if(c<=r && r-c <= n*2 && r+c <=n*2)
			{
			System.out.print("*");
			}
			else
			{
			System.out.print(" 	");
			}
			}
		System.out.println();
		}
	}
}
			