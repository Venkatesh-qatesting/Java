package Patterns;
import java.util.Scanner;

class Number_Triangle
{
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
	/*for (int r=1; r<=n; r++)
	{
		int a =1;
	for(int c=1; c<=n;c++)
	{
		if (r+c==n+1)			
		{
		System.out.print(a);
		}
		else if(r+c>=n+1 && (r+c)%2==0)
		{
			System.out.print(a+1);
		a++;
		}
		else  if(r+c>=n+1 && (r+c)%2==1)
		{
			System.out.print(a+1);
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
	}*/
	
	
	for (int r=1; r<=n;r++)
	{
		int a =1;
		for(int c=1; c<=n;c++)
		{
			if(r+c < n+1)
			{
				System.out.print(" ");
			}
			else
			{
				System.out.print(a);
				a++;
			}
		}
			System.out.println();
		}
	}
}