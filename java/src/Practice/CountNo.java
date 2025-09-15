package Practice;
import java.util.Scanner;

class CountNo
{
public static void main(String[]args)
{
Scanner sc = new Scanner(System.in);
System.out.println(" Enter a number to count no. of digits");
int a = sc.nextInt();
int count = 0;
/*-------------------------------------------For Loop---------------------------
for ( ; a!=0; count++)
{
a=a/10;
}
System.out.println("the number of digits in   are : "+count);
-------------------------------------------------------------------------------------*/
/*while(a!=0)
{
a=a/10;
count++;
}
System.out.println("the number of digits in   are : "+count);*/
//------------------------------------------------------------------------------------
do
{
a=a/10;
count++;
}while(a!=0);
System.out.println("the number of digits are :" +count);
}
}