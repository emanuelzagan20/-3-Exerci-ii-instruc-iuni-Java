import java.util.Scanner;

public class Ex2b {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati un numar:");
		int n = sc.nextInt();

		if(n == 1)
			System.out.println("UNU");
		else if(n == 2)
			System.out.println("DOI");
		else if(n == 3)
			System.out.println("TREI");
		else if(n == 4)
			System.out.println("PATRU");
		else if(n == 5)
			System.out.println("CINCI");
		else
			System.out.println("INVALID");
	}
}
