package Practice;


import java.util.Scanner;

class USDToINR
{
public static void main(String [] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the INR amount to convert to USD");
double a = sc.nextDouble();
System.out.println(toINR(a));
}

public static double toINR(double a)
{
double usd = 85;
double con = a/usd;
return con;
}
}