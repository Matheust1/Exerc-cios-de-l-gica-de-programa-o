import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Integer[] vect = new Integer[3];
		
		for (int i = 0; i < vect.length; i++) {
			System.out.println("Informe um número: ");
			vect[i] = sc.nextInt();
		}
		
		Arrays.sort(vect, Collections.reverseOrder());
		
		for (int x : vect) {
			System.out.print(x + ", ");
		}

		sc.close();
	}

}
