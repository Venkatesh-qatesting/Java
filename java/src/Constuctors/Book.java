package Constuctors;
class Book
{
	String BookName;
	double Price;
	String AuthorName;
	int Edition;
	public static void main(String[] args)
	{
		Book b1 = new Book();
		b1.BookName = "Ramayana";
		b1.Price = 2500.00;
		b1.AuthorName = "C Rajagopalachari";
		b1.Edition = 4;
		System.out.println("Name of book is : "+b1.BookName);
		System.out.println("Price of book is : "+b1.Price);
		System.out.println("Author of book is : "+b1.AuthorName);
		System.out.println("Edition of book is : "+b1.Edition);
		System.out.println("b1 Object Executed");
		System.out.println();
		
		Book b2 = new Book();		
		b2.BookName = "Gita";
		b2.Price = 299.00;
		b2.AuthorName = "Varun Aggarwal";
		b2.Edition = 2;
		System.out.println("Name of book is : "+b2.BookName);
		System.out.println("Price of book is : "+b2.Price);
		System.out.println("Author of book is : "+b2.AuthorName);
		System.out.println("Edition of book is : "+b2.Edition);
		System.out.println("b2 Object Executed");
		System.out.println();		
				
		Book b3 = new Book();		
		b3.BookName = "Wings of Fire";
		b3.Price = 325.00;
		b3.AuthorName = "APJ Abdul Kalam";
		b3.Edition = 1;
		System.out.println("Name of book is : "+b3.BookName);
		System.out.println("Price of book is : "+b3.Price);
		System.out.println("Author of book is : "+b3.AuthorName);
		System.out.println("Edition of book is : "+b3.Edition);
		System.out.println("b3 Object Executed");
		System.out.println();
		
		Book b4 = new Book();		
		b4.BookName = "The Purpose of life";
		b4.Price = 229.00;
		b4.AuthorName = "Harit Rana";
		b4.Edition = 3;
		System.out.println("Name of book is : "+b4.BookName);
		System.out.println("Price of book is : "+b4.Price);
		System.out.println("Author of book is : "+b4.AuthorName);
		System.out.println("Edition of book is : "+b4.Edition);
		System.out.println("b4 Object Executed");
		System.out.println();
		
		Book b5 = new Book();		
		b5.BookName = "Why I am an Atheist";
		b5.Price = 326.00;
		b5.AuthorName = "Bhagat Singh";
		b5.Edition = 2;
		System.out.println("Name of book is : "+b5.BookName);
		System.out.println("Price of book is : "+b5.Price);
		System.out.println("Author of book is : "+b5.AuthorName);
		System.out.println("Edition of book is : "+b5.Edition);
		System.out.println("b5 Object Executed");
	}
}