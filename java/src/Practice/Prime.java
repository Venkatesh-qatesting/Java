package Practice;
import java.util.Scanner;
class Prime
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number");
int a = sc.nextInt();
int count =0;
for (int i =1; i<=a; i++)
{
if(a%i==0)
{
count ++;
}
}
System.out.println(count ==2?"Prime": "Not Prime");
}
}