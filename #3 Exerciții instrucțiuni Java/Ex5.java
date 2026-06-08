import java.util.Scanner;

public class Ex5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati n:");
		int n = sc.nextInt();

		int suma = 0;
		int cnt = 0;
		int nr = 2;

		while(cnt < n) {
			suma = suma + nr;
			nr = nr + 2;
			cnt++;
		}

		System.out.println("suma: " + suma);
	}
}
