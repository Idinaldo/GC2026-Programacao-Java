import java.util.Scanner;

public class AgeValidator {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		String message;

		System.out.print("Type your age: ");
		int age = scanner.nextInt();
		if (age >= 18) {
			message = "You're at least 18 years old!";
		} else {
			message = "You're not 18 years old yet!";
		}

		System.out.println(message);
	}

}
