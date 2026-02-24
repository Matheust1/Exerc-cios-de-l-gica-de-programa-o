import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um valor: ");
		double n = sc.nextDouble();
		
		System.out.println("Reajuste de 5%: " + (n*1.05));

		sc.close();
	}

}
