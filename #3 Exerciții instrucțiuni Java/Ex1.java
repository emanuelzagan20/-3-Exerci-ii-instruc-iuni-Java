import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati un numar:");
		int n = sc.nextInt();

		if(n < 1 || n > 10)
			System.out.println("INVALID");
		else if(n > 5)
			System.out.println("ADMIS");
		else
			System.out.println("RESPINS");
	}
}
