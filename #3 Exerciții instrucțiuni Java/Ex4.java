import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("dati primul numar:");
		int a = sc.nextInt();
		System.out.println("dati al doilea numar:");
		int b = sc.nextInt();
		System.out.println("dati al treilea numar:");
		int c = sc.nextInt();

		int min = a;
		if(b < min)
			min = b;
		if(c < min)
			min = c;

		System.out.println("minimul: " + min);
	}
}
