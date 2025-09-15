package Practice;
import java.util.Scanner;
class Methodcall{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter a value");
int a = sc.nextInt();
System.out.println("enter b value greater  than a");
int b = sc.nextInt();
Print1_5(a,b);
}
public static void Print1_5(int a, int b){

for(int i=a; i<=b;i++)
{
System.out.println(i);
}
} 
}