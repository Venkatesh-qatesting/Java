package ConstructorOverloadingBetween_Classes;
class Marker
{
	String brand;
	int price;
	String color;
	String type;
	
	Marker(String brand, int price, String color, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Marker(String Brand, String color, int Price, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	
	Marker(String Brand, String color, String type, int Price)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Marker(int Price, String Brand, String color, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Marker()
	{
		this("NA",0,"NA","NA");
	}
	Marker(String brand)
	{
		this(brand,0,"NA","NA");
	}
	Marker(int price)
	{
		this("NA",price,"NA","NA");
	}
	Marker(String brand, int price)
	{
		this(brand,price,"NA","NA");
	}
	Marker(String brand, String type)
	{
		this(brand,0,type,"NA");
	}
	Marker(int price, String type)
	{
		this("NA",price,type,"NA");
	}
	Marker(String brand, int price, String type)
	{
		this(brand,price,type,"NA");
	}
	Marker(String brand, String type, int price)
	{
		this(brand,price,type,"NA");
	}
	Marker(int price, String brand, String type)
	{
		this(brand,price,type,"NA");
	}
}