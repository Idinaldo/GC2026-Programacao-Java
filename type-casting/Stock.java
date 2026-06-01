import java.util.Scanner;

public class Stock {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.printf("Type in the amount of product in stock: ");
		double wrongStockValue = scanner.nextDouble();
		System.out.printf("The correct amount of product in stock is: %d\n", (int) wrongStockValue);

	}

}
