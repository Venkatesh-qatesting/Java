package Practice;
import java.util.Scanner;

class PerfectNo
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println(" enter a no to find it is perfect or not");
	int n = sc.nextInt();
	int sum =0;
		for (int i =1; i<n; i++)
		{
			if(n%i == 0 )
			{
			sum = sum +i;
			}
		}
		System.out.println(sum == n?"perfect No":"Not a perfect No.");
	}
}