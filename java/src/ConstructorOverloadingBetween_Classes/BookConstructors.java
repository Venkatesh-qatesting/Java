package ConstructorOverloadingBetween_Classes;
class BookConstructors
{
	String Bookname;
	int Price;
	String Authorname;
	int Edition;
//Four arguments
	BookConstructors(String Bookname, int Price, String Authorname, int Edition)
	{
		this.Bookname = Bookname;
		this.Price = Price;
		this.Authorname = Authorname;
		this.Edition = Edition;
	}
		BookConstructors(String Bookname, String Authorname, int Price, int Edition)
	{
		this.Bookname = Bookname;
		this.Price = Price;
		this.Authorname = Authorname;
		this.Edition = Edition;
	}
	
		BookConstructors(int Price, String Bookname, String Authorname, int Edition)
	{
		this.Bookname = Bookname;
		this.Price = Price;
		this.Authorname = Authorname;
		this.Edition = Edition;
	}
		BookConstructors(int Price, int Edition, String Bookname, String Authorname)
	{
		this.Bookname = Bookname;
		this.Price = Price;
		this.Authorname = Authorname;
		this.Edition = Edition;
	}
		BookConstructors(int Price, String Bookname, int Edition, String Authorname)
	{
		this.Bookname = Bookname;
		this.Price = Price;
		this.Authorname = Authorname;
		this.Edition = Edition;
	}
//No arguments
	BookConstructors()
	{
		this("NA",0,"NA",0);
	}
//One argument
	BookConstructors(String Bookname)
	{
		this(Bookname,0,"NA",0);
	}
	/*BookConstructors(String Authorname)
	{
		this(Bookname,0,Authorname,0);
	}*/
	BookConstructors(int Price)
	{
		this("NA",Price,"NA",0);
	}
	/*BookConstructors(int Edition)
	{
		this("NA",0,"NA",Edition);
	}*/
//Two Arguments
	BookConstructors(String Bookname, int Price)
	{
		this(Bookname,Price,"NA",0);
	}
		BookConstructors(String Bookname, String Authorname)
	{
		this(Bookname,0,Authorname,0);
	}
		BookConstructors(int Edition, int Price)
	{
		this("NA",Price,"NA",Edition);
	}
		BookConstructors(int Price, String Bookname)
	{
		this("NA",Price,Bookname,0);
	}
//Three Arguments
	BookConstructors(String Bookname, int Price, String Authorname)
	{
		this(Bookname,Price,Authorname,0);
	}
	BookConstructors(String Bookname, String Authorname, int Price)
	{
		this(Bookname,Price,Authorname,0);
	}
	BookConstructors(int Price, String Bookname, String Authorname)
	{
		this(Bookname,Price,Authorname,0);
	}
}