package Patterns;
import java.util.Scanner;

class Number_Triangle_1To0_TopToDown
{
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
	for (int r=1; r<=n;r++)
	{

		for(int c=1; c<=n;c++)
		{
			if(r+c <=n+1 && (r+c)%2== 0)
			{
			System.out.print(1);
			}
			else if(r+c <=n+1 && (r+c)%2== 1)
			{
			System.out.print(0);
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