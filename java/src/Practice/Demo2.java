package Practice;
class Demo2{
static int a ;
static {
a=test();
System.out.println(a);
}
public static int test()
{
return 10+10;
}
public static void main(String [] args)    {
System.out.println(a);
}
}
