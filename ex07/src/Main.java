import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Primeiro valor booleano: ");
		boolean a = sc.nextBoolean();
		
		System.out.println("Segundo valor booleano: ");
		boolean b = sc.nextBoolean();
		
		if (a == true && b == true) {
			System.out.println("Ambos são verdadeiros");
		}
		else if (!a == true & !b == true) {
			System.out.println("Ambos são falsos");
		}
		else {
			System.out.println("Os valores são diferentes");
		}

		sc.close();
	}

}
