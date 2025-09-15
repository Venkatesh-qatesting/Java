package Members_of_class;
class Inc_Dec
{
	static int a,b;
	static
	{
		a=10;
		b=a++;
		System.out.println(a);
		System.out.println(b);
	}
	public static void main(String[] args)
	{
		System.out.println(a);
		System.out.println(b);
	}
	static
	{
		b=++b;
		a=a++ + b++ + ++a;
		System.out.println(a);
		System.out.println(b);
	}
}