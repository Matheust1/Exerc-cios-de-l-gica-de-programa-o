import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("A value:");
		int a = sc.nextInt();
		
		System.out.println("B value: ");
		int b = sc.nextInt();
		
		if (a == b) {
			int c = a + b;
			System.out.println(c);
		}
		
		else {
			int c = a * b;
			System.out.println(c);
		}

		sc.close();
	}

}
