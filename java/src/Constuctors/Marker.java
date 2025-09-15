package Constuctors;

class Marker
{
	String Brand;
	double Price;
	String Color;
	String Type;
	public static void main(String[] args)
	{
		Marker m1 = new Marker();
		m1.Brand = "Cello";
		m1.Price = 25.00;
		m1.Color = "Black";
		m1.Type = "Permanent";
		System.out.println("Name of Brand is : "+m1.Brand);
		System.out.println("Price of Marker is : "+m1.Price);
		System.out.println("Color of Marker is : "+m1.Color);
		System.out.println("Type of Marker is : "+m1.Type);
		System.out.println("m1 Object Executed");
		System.out.println();
		
		Marker m2 = new Marker();		
		m2.Brand = "TATA";
		m2.Price = 20.00;
		m2.Color = "Blue";
		m2.Type = "Chalk Markers";
		System.out.println("Name of Brand is : "+m2.Brand);
		System.out.println("Price of Marker is : "+m2.Price);
		System.out.println("Color of Marker is : "+m2.Color);
		System.out.println("Type of Marker is : "+m2.Type);
		System.out.println("m2 Object Executed");
		System.out.println();		
				
		Marker m3 = new Marker();		
		m3.Brand = "IKEA";
		m3.Price = 35.00;
		m3.Color = "Blue";
		m3.Type = "Chalk Markers";
		System.out.println("Name of Brand is : "+m3.Brand);
		System.out.println("Price of Marker is : "+m3.Price);
		System.out.println("Color of Marker is : "+m3.Color);
		System.out.println("Type of Marker is : "+m3.Type);
		System.out.println("m3 Object Executed");
		System.out.println();
		
		Marker m4 = new Marker();		
		m4.Brand = "Ikea";
		m4.Price = 30.00;
		m4.Color = "Blue";
		m4.Type = "	Permanent Marker";
		System.out.println("Name of Brand is : "+m4.Brand);
		System.out.println("Price of Marker is : "+m4.Price);
		System.out.println("Color of Marker is : "+m4.Color);
		System.out.println("Type of Marker is : "+m4.Type);
		System.out.println("m4 Object Executed");
		System.out.println();
		
		Marker m5 = new Marker();		
		m5.Brand = "Cello";
		m5.Price = 25.00;
		m5.Color = "Blue";
		m5.Type = "Chlak Markers";
		System.out.println("Name of Brand is : "+m5.Brand);
		System.out.println("Price of Marker is : "+m5.Price);
		System.out.println("Color of Marker is : "+m5.Color);
		System.out.println("Type of Marker is : "+m5.Type);
		System.out.println("m5 Object Executed");
	}
}