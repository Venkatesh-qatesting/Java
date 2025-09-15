package Assignments;
import java.util.Scanner;

class TimeTaken {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Distance travelled");
		double distance_travelled = sc.nextInt();
		System.out.println("Enter the Speed of vehicle");
		double speed = sc.nextInt();

		System.out.println(timeTaken(distance_travelled, speed));

	}

	public static double timeTaken(double a, double b) {
		double time = 0;
		time = a / b;
		return time;
	}
}