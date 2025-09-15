package Programs;
class decr {
	public static void main(String[] args) {
		int a = 10;
		int b = a--;
		int c = a--;
		System.out.println("value of a is: " + a); // 8
		System.out.println("value of b is: " + b);// 10
		System.out.println("value of c is: " + c);// 9
		/*
		 * int a = 10; int b = --a; System.out.println("value of a is: "+a); //9
		 * System.out.println("value of b is: "+b);//9
		 */

	}

}