import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
	    Scanner sc = new Scanner(System.in);

	    IO.println("Value: ");
	    double x = sc.nextDouble();

	    if (x%2 == 0) {
	        IO.println("Even");
	    }
	    else {
	        IO.println("Odd");
	    }

	    if (x >= 0) {
	        IO.println("Equal or greater than 0");
	    }

	    else {
	        IO.println("Less than 0");
	    }

	    sc.close();

	}

}
