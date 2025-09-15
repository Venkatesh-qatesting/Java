package Constructor_Overloading_With_Methods_ToDisplay;
import java.util.Scanner;
class Laptop
{
	String LaptopBrand;
	int Price;
	String Color;
	int Ram;
	int Rom;
	public static void display(Laptop b)
	{
		System.out.println("Laptop name is : "+b.LaptopBrand);
		System.out.println("Laptop Price is : "+b.Price);
		System.out.println("Laptop Color is : "+b.Color);
		System.out.println("Laptop Ram is : "+b.Ram);		
		System.out.println("Laptop Rom is : "+b.Rom);		
		System.out.println("---------------------------");
	}
// One Parameter
	public Laptop(String LaptopBrand)
	{
		this.LaptopBrand = LaptopBrand;
	}
// Two Parameters
		public Laptop(String LaptopBrand, int Price)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
	}
		public Laptop(int Price, String LaptopBrand)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
	}
	
		public Laptop(String LaptopBrand, String Color)
	{
		this.LaptopBrand = LaptopBrand;
		this.Color = Color;
	}
/*		public Laptop(String LaptopBrand, int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Ram = Ram;
	}
	public Laptop(int Ram, String LaptopBrand)
	{
		this.LaptopBrand = LaptopBrand;
		this.Ram = Ram;
	}*/
// Three Parameters
	public Laptop(String LaptopBrand, int Price, String Color)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Laptop(String LaptopBrand, String Color, int Price)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Laptop(int Price, String LaptopBrand, String Color)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Laptop(int Ram, String LaptopBrand, int Rom)
	{
		this.LaptopBrand = LaptopBrand;
		this.Ram = Ram;
		this.Rom = Rom;
	}
// Four Parameters
		public Laptop(String LaptopBrand, int Price, String Color,int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
	}
		public Laptop(String LaptopBrand, String Color,int Price,int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
	}
		public Laptop(int Ram,String LaptopBrand,String Color, int Price)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
	}
		public Laptop(int Price, String LaptopBrand, int Ram,String Color)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
	}
// Five Parameters
		public Laptop(String LaptopBrand, int Price, String Color,int Ram, int Rom)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
		public Laptop(String LaptopBrand, String Color,int Price,int Ram, int Rom)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
/*		public Laptop(String LaptopBrand, int Ram,String Color, int Price,int Rom)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}*/
		public Laptop(int Price, String LaptopBrand, int Ram,String Color, int Rom)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
		/*public Laptop(String LaptopBrand, int Price, String Color,int Rom, int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
		public Laptop(String LaptopBrand, String Color,int Rom, int Price,int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
		public Laptop(String LaptopBrand, int Rom,String Color, int Price, int Ram)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}*/
		public Laptop(int Rom, int Price, String LaptopBrand, int Ram,String Color)
	{
		this.LaptopBrand = LaptopBrand;
		this.Price = Price;
		this.Color = Color;
		this.Ram = Ram;
		this.Rom = Rom;
	}
	
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Laptop Name");
		String LaptopName1 = sc.next();
	Laptop l1 = new Laptop(LaptopName1);
		display(l1);
		System.out.println("Enter the Laptop Name and Color");
		String LaptopName2 = sc.next();
		String Color2 = sc.next();
	Laptop l2 = new Laptop(LaptopName2,Color2);
		display(l2);
		System.out.println("Enter the Laptop Name,price and Color");
		String LaptopName3 = sc.next();
		String Color3 = sc.next();
		int Price3 = sc.nextInt();
	Laptop l3 = new Laptop(LaptopName3,Price3,Color3);
		display(l3);
		System.out.println("Enter the Laptop Name,price,Ram and Color");
		String LaptopName4 = sc.next();
		String Color4 = sc.next();
		int Price4 = sc.nextInt();
		int Ram4 = sc.nextInt();
	Laptop l4 = new Laptop(LaptopName4,Price4,Color4,Ram4);
		display(l4);
		System.out.println("Enter the Laptop Name,price,Ram,Color and Rom");
		String LaptopName5 = sc.next();
		String Color5 = sc.next();
		int Price5 = sc.nextInt();
		int Ram5 = sc.nextInt();
		int Rom5= sc.nextInt();
	Laptop l5 = new Laptop(Color5,LaptopName5,Price5,Ram5,Rom5);
		display(l5);

	}
}