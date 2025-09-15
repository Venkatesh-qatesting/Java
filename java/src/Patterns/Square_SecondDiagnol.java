package Patterns;
import java.util.Scanner;
class Square_SecondDiagnol
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
				
		for(int r = 1; r<=n;r++)
		{
			for(int c = 1; c<=n;c++)
			{
			if(r+c==n+1)
			{
			System.out.print((char)(64+r));
			}
			else
			{
			System.out.print(" "+ (r+c) +" ");
			}
			}
		System.out.println();
		}
	}
}
			