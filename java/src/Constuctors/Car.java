package Constuctors;
class Car
{
	String Brand;
	double Price;
	String Color;
	public static void main(String[] args)
	{
		Car c1 = new Car();
		c1.Brand = "Volkswagon";
		c1.Price = 234500.00;
		c1.Color = "Red";
		System.out.println(c1.Brand);
		System.out.println(c1.Price);
		System.out.println(c1.Color);
		System.out.println("c1 Object Executed");
		System.out.println();
		
		Car c2 = new Car();		
		c2.Brand = "Audi";
		c2.Price = 2234500.00;
		c2.Color = "Black";
		System.out.println(c2.Brand);
		System.out.println(c2.Price);
		System.out.println(c2.Color);
		System.out.println("c2 Object Executed");
		System.out.println();		
				
		Car c3 = new Car();		
		c3.Brand = "BMW";
		c3.Price = 224500.00;
		c3.Color = "Black";
		System.out.println(c3.Brand);
		System.out.println(c3.Price);
		System.out.println(c3.Color);
		System.out.println("c3 Object Executed");
		System.out.println();
		
		Car c4 = new Car();		
		c4.Brand = "TATA";
		c4.Price = 129500.00;
		c4.Color = "Green";
		System.out.println(c4.Brand);
		System.out.println(c4.Price);
		System.out.println(c4.Color);
		System.out.println("c4 Object Executed");
		System.out.println();
		
		Car c5 = new Car();		
		c5.Brand = "RangeRover";
		c5.Price = 508500.00;
		c5.Color = "Red";
		System.out.println(c5.Brand);
		System.out.println(c5.Price);
		System.out.println(c5.Color);
		System.out.println("c5 Object Executed");
	}
}