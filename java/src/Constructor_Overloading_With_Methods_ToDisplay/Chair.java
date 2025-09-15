package Constructor_Overloading_With_Methods_ToDisplay;
class Chair
{
	String ChairBrand;
	int Price;
	String Color;
	String Type;
	public static void display(Chair b)
	{
		System.out.println("Chair name is : "+b.ChairBrand);
		System.out.println("Chair Price is : "+b.Price);
		System.out.println("Chair Color is : "+b.Color);
		System.out.println("Chair Type is : "+b.Type);
		System.out.println("---------------------------");
	}
	public Chair(String ChairBrand)
	{
		this.ChairBrand = ChairBrand;
	}
		public Chair(String ChairBrand, int Price)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
	}
		public Chair(int Price, String ChairBrand)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
	}
	
		public Chair(String ChairBrand, String Color)
	{
		this.ChairBrand = ChairBrand;
		this.Color = Color;
	}
		public Chair(String ChairBrand, int Price, String Color)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Chair(String ChairBrand, String Color, int Price)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Chair(int Price, String ChairBrand, String Color)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
	}
		public Chair(String ChairBrand, int Price, String Color,String Type)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
		public Chair(String ChairBrand, String Color,int Price,String Type)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
		public Chair(String ChairBrand, String Type,String Color, int Price)
	{
		this.ChairBrand = ChairBrand;
		this.Price = Price;
		this.Color = Color;
		this.Type = Type;
	}
	
	public static void main(String[] args)
	{
	Chair b1 = new Chair("Cello");
		display(b1);
	Chair b2 = new Chair("Cello","White");
		display(b2);
	Chair b3 = new Chair("Cello","White",399);
		display(b3);
	Chair b4 = new Chair("IKEA","Orange",299,"Plastic");
		display(b4);

	}
}