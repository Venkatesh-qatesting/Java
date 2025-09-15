package Members_of_class;
class Blocks_2
{
	static int a;
	static
	{
		a =10;
		System.out.println(a);
	}
	static
	{
		a =20;
		System.out.println(a);
	}
	public static void main(String[] args)
	{
		System.out.println(a);
	}
}
	