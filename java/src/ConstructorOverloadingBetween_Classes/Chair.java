package ConstructorOverloadingBetween_Classes;
class Chair
{
	String brand;
	int price;
	String color;
	String type;
	
	Chair(String brand, int price, String color, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Chair(String Brand, String color, int Price, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	
	Chair(String Brand, String color, String type, int Price)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Chair(int Price, String Brand, String color, String type)
	{
		this.brand= brand;
		this.price= price;
		this.color= color;
		this.type= type;
	}
	Chair()
	{
		this("NA",0,"NA","NA");
	}
	Chair(String brand)
	{
		this(brand,0,"NA","NA");
	}
	Chair(int price)
	{
		this("NA",price,"NA","NA");
	}
	Chair(String brand, int price)
	{
		this(brand,price,"NA","NA");
	}
	Chair(String brand, String type)
	{
		this(brand,0,type,"NA");
	}
	Chair(int price, String type)
	{
		this("NA",price,type,"NA");
	}
	Chair(String brand, int price, String type)
	{
		this(brand,price,type,"NA");
	}
	Chair(String brand, String type, int price)
	{
		this(brand,price,type,"NA");
	}
	Chair(int price, String brand, String type)
	{
		this(brand,price,type,"NA");
	}
}