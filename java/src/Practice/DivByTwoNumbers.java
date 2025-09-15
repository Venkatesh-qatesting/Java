package Practice;
import java.util.Scanner;

class DivByTwoNumbers
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter starting Number");
int a = sc.nextInt();
System.out.println("Enter Ending Number");
int b = sc.nextInt();
do
//while(a<=b)
//for (int i =a; i<=b; i++)
{
if (a%3==0 && a%9 == 0)
{
System.out.println("the number dividible by 3 and 9 is : "+a);
}
a++;
}while(a<=b);
}
}