package Practice;
import java.util.Scanner;

class OddRangeWhile
{
 public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the starting no.");
	int a = sc.nextInt();
	System.out.println("Enter the ending no.");
	int b = sc.nextInt();
//-------------------------------------------------------------------------------------------------------
		for (int i = a; i <=b; i++)
		{
		if(i%2!=0)
		{
			System.out.println("Even Numbers are." + i);
		}
		}
//-------------------------------------------------------------------------------------------------------------*/
/*	while (a<=b)
	{
		if(a%2!=0)
		{
		System.out.println("Even Numbers are." + a);
		}
	a++;
	}
--------------------------------------------------------------------------------------------------------*/
	/*do
	{
		if(a%2 !=0)
		{
		System.out.println("Even numbers are : " +a);
		}
	a++;
	}while(a<=b);*/
	}
}