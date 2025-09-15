package ConstructorOverloadingBetween_Classes;
class Laptop
{
	String brand;
	int price;
	String color;
	int Ram;
	int Rom;
//Five args
	Laptop(String brand, int price, String color, int Ram, int Rom)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
		this.Rom= Rom;
	}
	Laptop(String brand, int price, int Ram, String color, int Rom)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
		this.Rom= Rom;
	}
	Laptop( int Ram, String brand, int price, String color, int Rom)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
		this.Rom= Rom;
	}
//Four args
	Laptop(String Brand, String color, int Price, int Ram)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
	}
		Laptop(String Brand, int Price, int Ram, String color)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
	}
	
	Laptop(String Brand, int Ram, String color, int Price)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
	}
	Laptop(int Price, String Brand, String color, int Ram)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.Ram= Ram;
	}
	Laptop()
	{
		this("NA",0,"NA",0);
	}
	Laptop(String brand)
	{
		this(brand,0,"NA",0,0);
	}
	Laptop(int price)
	{
		this("NA",price,"NA",0,0);
	}
	Laptop(String brand, int price)
	{
		this(brand,price,"NA",0,0);
	}
	/*Laptop(String brand, int Ram)
	{
		this(brand,0,Ram,"NA");
	}*/
	Laptop(int price, int Ram)
	{
		this("NA",price,Ram,"NA");
	}
	Laptop(String brand, int price, int Ram)
	{
		this(brand,price,Ram,"NA");
	}
	Laptop(String brand, int price, String color)
	{
		this(brand,price,color,0,0);
	}
	Laptop(int price, String brand, int Ram)
	{
		this(brand,price,Ram,"NA");
	}
}