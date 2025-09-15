package Patterns;
import java.util.Scanner;

class Alpha_Triangle_UpToDown
{
	public static void main(String [] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter n value");
	int n = sc.nextInt();	
	for (int r=1; r<=n;r++)
	{
		char ch ='a';
		for(int c=1; c<=n;c++)
		{
			if(r>=c && (r+c)%2==0)
			{
			System.out.print(ch);
			ch++;
			}
			else if (r>=c && (r+c)%2==1)
			{
			System.out.print(ch);
			ch++;
			}
			{
			System.out.print(" ");
			}
		}
			System.out.println();
		}
	}
}