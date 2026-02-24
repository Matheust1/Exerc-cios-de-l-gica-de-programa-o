import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
	    Scanner sc = new Scanner(System.in);

	    IO.println("Value of A: ");
	    int a = sc.nextInt();

	    IO.println("Value of B: ");
	    int b = sc.nextInt();

	    IO.println("Value of C: ");
	    int c = sc.nextInt();

	    int sum = a + b;

	    IO.println(sum);

	    if (sum >= c) {
	        IO.println("Not less than c");
	    }
	    else {
	        IO.println("Less than c");
	    }

	    sc.close();
	}

}
