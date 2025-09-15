package Patterns;
import java.util.Scanner;

class Number_Triangle_UpToDown
{
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
	for (int r=1; r<=n;r++)
	{
		int a =1;
		for(int c=1; c<=n;c++)
		{
			if(r+c <= n+1)
			{
				System.out.print(a);
				a++;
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