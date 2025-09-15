package Constuctors;
class Chair
{
	String Brand;
	double Price;
	String Color;
	String Type;
	public static void main(String[] args)
	{
		Chair ch1 = new Chair();
		ch1.Brand = "Cello";
		ch1.Price = 2500.00;
		ch1.Color = "Cream";
		ch1.Type = "Plastic";
		System.out.println("Name of Brand is : "+ch1.Brand);
		System.out.println("Price of Chair is : "+ch1.Price);
		System.out.println("Color of Chair is : "+ch1.Color);
		System.out.println("Type of chair is : "+ch1.Type);
		System.out.println("ch1 Object Executed");
		System.out.println();
		
		Chair ch2 = new Chair();		
		ch2.Brand = "TATA";
		ch2.Price = 1999.00;
		ch2.Color = "Brown";
		ch2.Type = "Fibre";
		System.out.println("Name of Brand is : "+ch2.Brand);
		System.out.println("Price of Chair is : "+ch2.Price);
		System.out.println("Color of Chair is : "+ch2.Color);
		System.out.println("Type of chair is : "+ch2.Type);
		System.out.println("ch2 Object Executed");
		System.out.println();		
				
		Chair ch3 = new Chair();		
		ch3.Brand = "IKEA";
		ch3.Price = 1325.00;
		ch3.Color = "White";
		ch3.Type = "Steel";
		System.out.println("Name of Brand is : "+ch3.Brand);
		System.out.println("Price of Chair is : "+ch3.Price);
		System.out.println("Color of Chair is : "+ch3.Color);
		System.out.println("Type of chair is : "+ch3.Type);
		System.out.println("ch3 Object Executed");
		System.out.println();
		
		Chair ch4 = new Chair();		
		ch4.Brand = "SpaceCraft";
		ch4.Price = 2299.00;
		ch4.Color = "Beige";
		ch4.Type = "Glider Chair";
		System.out.println("Name of Brand is : "+ch4.Brand);
		System.out.println("Price of Chair is : "+ch4.Price);
		System.out.println("Color of Chair is : "+ch4.Color);
		System.out.println("Type of chair is : "+ch4.Type);
		System.out.println("ch4 Object Executed");
		System.out.println();
		
		Chair ch5 = new Chair();		
		ch5.Brand = "Anjwar";
		ch5.Price = 3261.00;
		ch5.Color = "Rosewood";
		ch5.Type = "Standard";
		System.out.println("Name of Brand is : "+ch5.Brand);
		System.out.println("Price of Chair is : "+ch5.Price);
		System.out.println("Color of Chair is : "+ch5.Color);
		System.out.println("Type of chair is : "+ch5.Type);
		System.out.println("ch5 Object Executed");
	}
}