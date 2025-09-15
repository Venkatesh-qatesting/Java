package Members_of_class;
class Blocks
{
		static
		{
			System.out.println("A");
		}
		static int a =10;
		static int b =20;
		public static void main(String[] args)
		{
			System.out.println("Main");
			System.out.println("the value of static variable a is : "+a);
			System.out.println("the value of static variable b is : "+b);
			int a =40;
			int b =30;
			System.out.println("the value of local variable a is : "+a);
			System.out.println("the value of local variable b is : "+b);
			System.out.println("the addition of local variable a&b is : "+(a+b));			
			System.out.println("the addition of static variable a&b is : "+(Blocks.a+b));
		}
		static 
		{
			System.out.println("B");
		}
}