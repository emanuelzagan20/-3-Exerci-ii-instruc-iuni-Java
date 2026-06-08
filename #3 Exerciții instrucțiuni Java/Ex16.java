import java.util.Scanner;

public class Ex16 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati n:");
		int n = sc.nextInt();

		while(n > 0) {
			int cifra = n % 10;
			System.out.println(cifra);
			n = n / 10;
		}
	}
}
