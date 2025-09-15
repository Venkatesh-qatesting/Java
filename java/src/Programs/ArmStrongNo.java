package Programs;
class ArmStrongNo {
	public static void main(String[] args) {
		for (int k = 1; k <= 1000; k++) {
			int n = k;
			int c = 0;
			int copy = n;
			int sum = 0;
			while (copy != 0) {
				copy = copy / 10;
				c++;
			}
			while (n != 0) {
				int b = n % 10;
				int pow = 1;
				for (int i = 1; i <= c; i++) {
					pow = pow * b;
				}
				sum = sum + pow;
				n = n / 10;
			}
			if (sum == k) {
				System.out.println("Armstrong numbers are : " + sum);
			}
		}
	}

}