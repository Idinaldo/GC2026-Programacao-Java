import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Type a number: ");
		int number = scanner.nextInt();

		if (number % 2 == 0) {
			System.out.printf("The number %d is even.\n", number);
		} else {
			System.out.printf("The number %d is odd.\n", number);
		}
	}

}
