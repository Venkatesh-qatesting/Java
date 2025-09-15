package Constructor_Overloading_With_Methods_ToDisplay;
import java.util.Scanner;
class Car
{
	String Brand;
	int Price;
	String Color;
	public static void display(Car c)
	{
		System.out.println("Car name is : "+c.Brand);
		System.out.println("Car Price is : "+c.Price);
		System.out.println("Car Color is : "+c.Color);
		System.out.println("---------------------------");
	}
	public Car(String Brand)
	{
		this.Brand = Brand;
	}
		public Car(String Brand, int Price)
	{
		this.Brand = Brand;
		this.Price = Price;
	}
		public Car(int Price, String Brand)
	{
		this.Brand = Brand;
		this.Price = Price;
	}
	
		public Car(String Brand, String Color)
	{
		this.Brand = Brand;
		this.Color = Color;
	}
		public Car(String Brand, int Price, String Color)
	{
		this.Brand = Brand;
		this.Price = Price;
		this.Color = Color;
	}
		public Car(String Brand, String Color, int Price)
	{
		this.Brand = Brand;
		this.Price = Price;
		this.Color = Color;
	}
		public Car(int Price, String Brand, String Color)
	{
		this.Brand = Brand;
		this.Price = Price;
		this.Color = Color;
	}
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Car Name");
		String Brand1 = sc.next();
	Car c1 = new Car(Brand1);
		display(c1);
	System.out.println("Enter Car Name and Color");
		String Brand2 = sc.next();
		String Color1 = sc.next();
	Car c2 = new Car(Brand1,Color1);
		display(c2);
	System.out.println("Enter Car Name,Price and Color");
		String Brand3 = sc.next();
		String Color2 = sc.next();
		int Price = sc.nextInt();
	Car c3 = new Car(Brand3,Color2,Price);
		display(c3);
	}
}