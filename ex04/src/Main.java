import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um número inteiro: ");
		int n = sc.nextInt();
		
		System.out.println("Antecessor: " + (n-1) + "\nSucessor: " + (n+1));
		
		sc.close();
	}

}
