import java.util.Scanner;

public class Ex19 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati n:");
		int n = sc.nextInt();

		int invers = 0;
		while(n > 0) {
			int cifra = n % 10;
			invers = invers * 10 + cifra;
			n = n / 10;
		}

		System.out.println("inversul: " + invers);
	}
}
