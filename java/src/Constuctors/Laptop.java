package Constuctors;
class Laptop
{
	String Brand;
	double Price;
	String Color;
	int Ram;
	int Rom;
	public static void main(String[] args)
	{
		Laptop l1 = new Laptop();
		l1.Brand = "Acer";
		l1.Price = 25000.00;
		l1.Color = "Black";
		l1.Ram = 6;
		l1.Rom = 128;
		System.out.println("Name of Brand is : "+l1.Brand);
		System.out.println("Price of Laptop is : "+l1.Price);
		System.out.println("Color of Laptop is : "+l1.Color);
		System.out.println("Ram of Laptop is : "+l1.Ram);
		System.out.println("Rom of Laptop is : "+l1.Rom);
		System.out.println("l1 Object Executed");
		System.out.println();
		
		Laptop l2 = new Laptop();		
		l2.Brand = "Acer";
		l2.Price = 30000.00;
		l2.Color = "Blue";
		l2.Ram = 8;
		l2.Rom = 128;
		System.out.println("Name of Brand is : "+l2.Brand);
		System.out.println("Price of Laptop is : "+l2.Price);
		System.out.println("Color of Laptop is : "+l2.Color);
		System.out.println("Ram of Laptop is : "+l2.Ram);
		System.out.println("Rom of Laptop is : "+l2.Rom);
		System.out.println("l2 Object Executed");
		System.out.println();		
				
		Laptop l3 = new Laptop();		
		l3.Brand = "DELL";
		l3.Price = 35000.00;
		l3.Color = "Black";
		l3.Ram = 8;
		l3.Rom = 128;
		System.out.println("Name of Brand is : "+l3.Brand);
		System.out.println("Price of Laptop is : "+l3.Price);
		System.out.println("Color of Laptop is : "+l3.Color);
		System.out.println("Ram of Laptop is : "+l3.Ram);
		System.out.println("Rom of Laptop is : "+l3.Rom);
		System.out.println("l3 Object Executed");
		System.out.println();
		
		Laptop l4 = new Laptop();		
		l4.Brand = "HP";
		l4.Price = 48000.00;
		l4.Color = "Blue";
		l4.Ram = 12;
		l4.Rom = 256;	
		System.out.println("Name of Brand is : "+l4.Brand);
		System.out.println("Price of Laptop is : "+l4.Price);
		System.out.println("Color of Laptop is : "+l4.Color);
		System.out.println("Ram of Laptop is : "+l4.Ram);
		System.out.println("Rom of Laptop is : "+l4.Rom);
		System.out.println("l4 Object Executed");
		System.out.println();
		
		Laptop l5 = new Laptop();		
		l5.Brand = "ASUS";
		l5.Price = 100000.00;
		l5.Color = "Blue";
		l5.Ram = 16;
		l5.Rom = 512;		
		System.out.println("Name of Brand is : "+l5.Brand);
		System.out.println("Price of Laptop is : "+l5.Price);
		System.out.println("Color of Laptop is : "+l5.Color);
		System.out.println("Ram of Laptop is : "+l5.Ram);
		System.out.println("Rom of Laptop is : "+l5.Rom);
		System.out.println("l5 Object Executed");
	}
}