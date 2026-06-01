import java.util.Scanner;

public class CurrencyConversor {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		double valorReais;
		double valorDolares;
		int option;
		double exchangeRate = 5.25;

		System.out.println("Welcome to the Currency Conversor!");
		while (true) {
			System.out.println("-------------------------------");
			System.out.print("1. Convert from BRL to USD\n2. Convert from USD to BRL\n");
			System.out.print("Type your choice code: ");
			option = scanner.nextInt();

			if (option > 0 && option < 3) break;
		}
		System.out.print("Type in the amount you want to convert: ");

		if (option == 1) {
			System.out.print("R$ ");
			valorReais = scanner.nextDouble();
			valorDolares = valorReais / exchangeRate;
			System.out.printf("R$%.2f is equals to US$%.2f.\n", valorReais, valorDolares);
		} else {
			System.out.printf("US$ ");
			valorDolares = scanner.nextDouble();
			valorReais = valorDolares * exchangeRate;
			System.out.printf("US$%.2f is equals to R$%.2f.\n", valorDolares, valorReais);
		}
	}

}
