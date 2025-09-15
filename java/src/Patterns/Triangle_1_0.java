
package Patterns;
import java.util.Scanner;
class Triangle_1_0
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
			if(r>=c && (r+c)%2 == 0)
			{
			System.out.print("1");
			}
			else if(r>=c && (r+c)%2 == 1)
			{
			System.out.print("0");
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
			