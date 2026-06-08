import java.util.Scanner;

public class Ex9 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati n:");
		int n = sc.nextInt();

		boolean prim = true;
		int i = 2;
		while(i < n) {
			if(n % i == 0)
				prim = false;
			i++;
		}

		if(prim == true)
			System.out.println(n + " este prim");
		else
			System.out.println(n + " nu este prim");
	}
}
