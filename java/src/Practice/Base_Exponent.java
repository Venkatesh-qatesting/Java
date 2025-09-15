package Practice;
import java.util.Scanner;
class Base_Exponent
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the base value");
int a = sc.nextInt();
System.out.println("Enter the Exponent value");
int b = sc.nextInt();
int power =1;
for (int i =1; i<= b;i++)
{
power = power *a;
}
System.out.println("value of Exponent and base value is : "+power);

}
}