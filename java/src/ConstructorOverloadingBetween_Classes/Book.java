package ConstructorOverloadingBetween_Classes;
class Book
{
	public static void display(BookConstructors b)
	{
		System.out.println("Bookname is : "+b.Bookname);
		System.out.println("Authorname is : "+b.Authorname);
		System.out.println("Price is : "+b.Price);
		System.out.println("Edition is : "+b.Edition);
		System.out.println("-------------------");
	}
	public static void main(String[] args)
	{
		BookConstructors b1 = new BookConstructors();
		display(b1);
		BookConstructors b2 = new BookConstructors("Wings of Fire",200);
		display(b2);
		BookConstructors b3 = new BookConstructors("Wings of Fire",200,"Bhagath Singh");
		display(b3);
		BookConstructors b4 = new BookConstructors("Wings of Fire",200,"Bhagath Singh",3);
		display(b4);
	}
}