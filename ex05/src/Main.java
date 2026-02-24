import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite o salário: ");
		double salMin = 1293.20;
		double sal = sc.nextDouble();
		
		double result = sal/salMin;
		
		System.out.printf("%.2f salários mínimos", result);
		
		sc.close();
	}

}
