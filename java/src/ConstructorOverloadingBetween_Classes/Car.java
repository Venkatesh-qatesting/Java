package ConstructorOverloadingBetween_Classes;
class Car
{
	String brand;
	String color;
	int price;
	
	Car(String brand, String color, int price)
	{
		this.brand = brand;
		this.price = price;
		this.color = color;
	}
	Car()
	{
		this("NA","NA",0);
	}
	Car(String brand)
	{
		this(brand, "NA",0);
	}
	Car(String brand, int price)
	{
		this(brand, "NA", price);
	}
}