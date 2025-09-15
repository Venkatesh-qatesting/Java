package Constructor_Overloading_With_Methods_ToDisplay;
class Book
{
	String BookName;
	int Price;
	String AuthorName;
	int Edition;
	public static void display(Book b)
	{
		System.out.println("Book name is : "+b.BookName);
		System.out.println("Book Price is : "+b.Price);
		System.out.println("Book Authorname is : "+b.AuthorName);
		System.out.println("Book Edition is : "+b.Edition);
		System.out.println("---------------------------");
	}
	public Book(String BookName)
	{
		this.BookName = BookName;
	}
		public Book(String BookName, int Price)
	{
		this.BookName = BookName;
		this.Price = Price;
	}
		public Book(int Price, String BookName)
	{
		this.BookName = BookName;
		this.Price = Price;
	}
	
		public Book(String BookName, String AuthorName)
	{
		this.BookName = BookName;
		this.AuthorName = AuthorName;
	}
		public Book(String BookName, int Price, String AuthorName)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
	}
		public Book(String BookName, String AuthorName, int Price)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
	}
		public Book(int Price, String BookName, String AuthorName)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
	}
		public Book(String BookName, int Price, String AuthorName,int Edition)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
		this.Edition = Edition;
	}
		public Book(String BookName, String AuthorName,int Price,int Edition)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
		this.Edition = Edition;
	}
		public Book(String BookName, int Edition,int Price, String AuthorName)
	{
		this.BookName = BookName;
		this.Price = Price;
		this.AuthorName = AuthorName;
		this.Edition = Edition;
	}
	
	public static void main(String[] args)
	{
	Book b1 = new Book("Wings of Fire");
		display(b1);
	Book b2 = new Book("Wings of Fire","Bhagath Singh");
		display(b2);
	Book b3 = new Book("Wings of Fire","Bhagath Singh",299);
		display(b3);
	Book b4 = new Book("Wings of Fire","Bhagath Singh",299,2);
		display(b4);

	}
}