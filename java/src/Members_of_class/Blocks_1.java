package Members_of_class;

class Blocks_1
{
		static
		{
			System.out.println("A");
		}
		static int a;
		static int b;
		public static void main(String[] args)
		{
			System.out.println("Main");
			System.out.println("the value of static variable a is : "+a);
			System.out.println("the value of static variable b is : "+b);
			a =40;
			b =30;
			System.out.println("the value of static variable a is : "+a);
			System.out.println("the value of static variable b is : "+b);
			System.out.println("the addition of static variable a&b is : "+(a+b));
			b=a;
			System.out.println("the value of static variable b is : "+b);
			System.out.println("the addition of static variable a&b is : "+(Blocks_1.a+b));
		}
		static 
		{
			System.out.println("B");
		}
}