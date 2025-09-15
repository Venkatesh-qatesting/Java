package ConstructorOverloadingBetween_Classes;
class Laptop_main
{
	public static void display(Laptop c)
	{
		System.out.println("Brand name is : "+c.brand);
		System.out.println("Price is : "+c.price);
		System.out.println("Laptop Ram is : "+c.Ram);
		System.out.println("Laptop Rom is : "+c.Rom);
		System.out.println("Laptop Color is : "+c.color);
		System.out.println("------------------------");
		
	}
	public static void main(String[] args)
	{
		Laptop l1 = new Laptop();
		display(l1);
		Laptop l2 = new Laptop("Cello");
		display(l2);
		Laptop l3 = new Laptop("Cello",30);
		display(l3);	
		Laptop l4 = new Laptop("Cello",30,"blue");
		display(l4);
		Laptop l5 = new Laptop("Cello",25,"black",12);
		display(l5);
		Laptop l6 = new Laptop("Cello",25,"black",12,512);
		display(l6);

	}
}