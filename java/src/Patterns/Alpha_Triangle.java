package Patterns;
import java.util.Scanner;

class Alpha_Triangle
{
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
	char ch = 'a';
	for (int r=1; r<=n; r++)
	{
	for(int c=1; c<=n;c++)
	{
		if (r+c>=n+1)
		{
		System.out.print(" "+(ch));
		ch++;
		}
		else{
			System.out.print(" ");
		}
	}
	System.out.println();
	}
	}
	}