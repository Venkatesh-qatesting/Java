package Practice;
import java.util.Scanner;

class FirstStringRev
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a number");
int a = sc.nextInt();
int rev = 0;
while(a!=0)
{
int d = a%10;
rev = rev*10 + d;
a=a/10;
}
if (rev%2==0)
{
System.out.println(rev+ " is Even");
}
else{
System.out.println(rev+ " is Odd");
}
}
}