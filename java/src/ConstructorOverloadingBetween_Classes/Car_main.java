package ConstructorOverloadingBetween_Classes;
class Car_main
{
	public static void display(Car c)
	{
		System.out.println("Car Brand is : "+ c.brand);
		System.out.println("Car Color is : "+ c.color);
		System.out.println("Car Brand is : "+ c.price);
		System.out.println("--------------------");
	}
	public static void main(String[] args)
	{
		Car c1 = new Car();
		display(c1);
		Car c2 = new Car("TATA");
		display(c2);
		Car c3 = new Car("TATA",39900);
		display(c3);	
		Car c4 = new Car("TATA","Red", 39900);
		display(c4);
	}
}