package Programs;
class Logical {
	public static void main(String[] args) {
		int a = 20, b = 30, c = 20;
//----------------------------------------------AND-------------------------------------
		System.out.println(a >= b && b >= c);
		System.out.println(a >= c && b >= c);
//----------------------------------------------OR-------------------------------------
		System.out.println(a >= b || a > c);
		System.out.println(a >= c || b > c);
//----------------------------------------------NOT-------------------------------------
		System.out.println(!true);
		System.out.println(!(a < b));
	}
}