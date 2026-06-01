import java.util.Scanner;

public class CategoryClassification {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.print("Type the product's price: ");
		double price = scanner.nextDouble();

		System.out.print("Category of the product: ");
		if (price <= 50.00) {
			System.out.println("Economic");
		} else if (price >= 50.01 && price <= 200) {
			System.out.println("Intermediate");
		} else {
			System.out.println("Premium");
		}


	}

}
