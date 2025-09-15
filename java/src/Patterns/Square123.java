package Patterns;
import java.util.Scanner;
class Square123
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();
				
		for(int r = 1; r<=n;r++)
		{
		int a=r;
			for(int c = 1; c<=n;c++)
			{
			if(a>=c)
			{
			System.out.print(a+" ");
			a+=n;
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
			