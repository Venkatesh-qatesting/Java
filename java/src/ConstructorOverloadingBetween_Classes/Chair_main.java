package ConstructorOverloadingBetween_Classes;
class Chair_main
{
	public static void display(Chair c)
	{
		System.out.println("Brand name is : "+c.brand);
		System.out.println("Price is : "+c.price);
		System.out.println("Chair Type is : "+c.type);
		System.out.println("Chair Color is : "+c.color);
		System.out.println("------------------------");
		
	}
	public static void main(String[] args)
	{
		Chair c1 = new Chair();
		display(c1);
		Chair c2 = new Chair("Cello");
		display(c2);
		Chair c3 = new Chair("Cello",399);
		display(c3);	
		Chair c4 = new Chair("Cello",399,"Red");
		display(c4);
		Chair c5 = new Chair("Cello",399,"Red","Fibre");
		display(c5);
	}
}