import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati primul numar:");
		int a = sc.nextInt();
		System.out.println("dati al doilea numar:");
		int b = sc.nextInt();

		boolean aPar = (a % 2 == 0);
		boolean bPar = (b % 2 == 0);

		if(aPar == true && bPar == true) {
			double med = (a + b) / 2.0;
			System.out.println("media: " + med);
		} else if(aPar == false && bPar == false) {
			int prod = a * b;
			System.out.println("produsul: " + prod);
		} else {
			int suma = a + b;
			System.out.println("suma: " + suma);
		}
	}
}
