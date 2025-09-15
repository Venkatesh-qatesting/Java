package Programs;
import java.util.Scanner;

class EMP_UserInput {
	public static void main(String[] args) {
		Scanner emp = new Scanner(System.in);
		System.out.println("Enter employee ID in Number");
		int emp_ID = emp.nextInt(); /*
									 * EMP_UserInput.java:9: error: cannot find symbol int emp_ID =emp.nextint(); ^
									 * symbol: method nextint() location: variable emp of type Scanner
									 * EMP_UserInput.java:13: error: cannot find symbol long Phone_Number =
									 * emp.nextlong(); ^ symbol: method nextlong() location: variable emp of type
									 * Scanner 2 errors
									 */
		System.out.println("Enter employee Name in string");
		String emp_Name = emp.next();
		System.out.println("Enter employee Phone_Number in long  ");
		long Phone_Number = emp.nextLong();
		System.out.println("Enter employee Role in string");
		String emp_Role = emp.next();
		System.out.println("Enter employee Salary with Decimals");
		Double emp_Salary = emp.nextDouble();
		System.out.println("Enter employee Address in string");
		String emp_Address = emp.next(); // if i use nestLine() it is not taking the input from the user.
		System.out.println("Enter employee Gender in string");
		String emp_Gender = emp.next();
		System.out.print("");

		System.out.println("Entered Employee Id is : " + emp_ID);
		System.out.println("Entered Employee Name is : " + emp_Name);
		System.out.println("Entered Employee Phone Number is : " + Phone_Number);
		System.out.println("Entered Employee Role is : " + emp_Role);
		System.out.println("Entered Employee Salary is : " + emp_Salary);
		System.out.println("Entered Employee Id Address is : " + emp_Address);
		System.out.println("Entered Employee Gender is : " + emp_Gender);

	}

}