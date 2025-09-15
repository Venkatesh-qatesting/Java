package Members_of_class;
class Blocks_3
{
	static int a;
	static
	{
	a = test(a);
	System.out.println(a);
	a=a*2;
	}
	public static int test(int a)
	{
	return 10+20;
	}
	public static void main(String[] args)
	{
	System.out.println(a);
	System.out.println(Blocks_3.a-5+10);
	}
}
	
	