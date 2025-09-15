package Constructor_Overloading_With_Methods_ToDisplay;

class Marker
{
	String MarkerBrand;
	int Price;
	String Color;
	String Type;
	public static void display(Marker b)
	{
		System.out.println("Marker name is : "+b.MarkerBrand);
		System.out.println("Marker Price is : "+b.Price);
		System.out.println("Marker Color is : "+b.Color);
		System.out.println("Marker Type is : "+b.Type);
		System.out.println("---------------------------");
	}
	public Marker(String MarkerBrand)
	{
		this.MarkerBrand = MarkerBrand;
	}
		public Marker(String MarkerBrand, int Price)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
	}
		public Marker(int Price, String MarkerBrand)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
	}
	
		public Marker(String MarkerBrand, String Color)
	{
		this.MarkerBrand = MarkerBrand;
		this.Color = Color;
	}
		public Marker(String MarkerBrand, int Price, String Color)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Marker(String MarkerBrand, String Color, int Price)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Marker(int Price, String MarkerBrand, String Color)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Marker(String MarkerBrand, int Price, String Color,String Type)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
		public Marker(String MarkerBrand, String Color,int Price,String Type)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
		public Marker(String MarkerBrand, String Type,String Color, int Price)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
		public Marker(int Price, String MarkerBrand, String Type,String Color)
	{
		this.MarkerBrand = MarkerBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
	
	
	public static void main(String[] args)
	{
	Marker b1 = new Marker("Cello");
		display(b1);
	Marker b2 = new Marker("Cello","Blue");
		display(b2);
	Marker b3 = new Marker("Cello",20,"Black");
		display(b3);
	Marker b5 = new Marker("Cello",20,"Chalk liquid","Black");
		display(b5);
	Marker b4 = new Marker("IKEA","Black",25,"Permanent");
		display(b4);

	}
}