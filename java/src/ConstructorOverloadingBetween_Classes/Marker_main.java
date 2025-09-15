package ConstructorOverloadingBetween_Classes;
class Marker_main
{
	public static void display(Marker c)
	{
		System.out.println("Brand name is : "+c.brand);
		System.out.println("Price is : "+c.price);
		System.out.println("Marker Type is : "+c.type);
		System.out.println("Marker Color is : "+c.color);
		System.out.println("------------------------");
		
	}
	public static void main(String[] args)
	{
		Marker m1 = new Marker();
		display(m1);
		Marker m2 = new Marker("Cello");
		display(m2);
		Marker m3 = new Marker("Cello",30);
		display(m3);	
		Marker m4 = new Marker("Cello",30,"blue");
		display(m4);
		Marker m5 = new Marker("Cello",25,"black","Permanent");
		display(m5);
	}
}