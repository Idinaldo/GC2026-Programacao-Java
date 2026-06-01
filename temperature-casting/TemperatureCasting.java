import java.util.Scanner;

public class TemperatureCasting {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		char choice, notChosen;
		double temperatureToConvert, convertedTemperature;
		while (true) {
			System.out.print("Do you want to convert from Celsius or Fahrenheit? [C or F]: ");
			choice = scanner.next().toUpperCase().charAt(0);
			if (choice != 'C' && choice != 'F') continue;
			if (choice == 'C') notChosen = 'F';
			else notChosen = 'C';
			break;
		}

		System.out.printf("You chose to convert from °%c to °%c!\n", notChosen, choice);
		System.out.printf("Enter the temperature in °%c: ", choice);
		temperatureToConvert = scanner.nextDouble();


		if (choice == 'C') {
			convertedTemperature = temperatureToConvert * 9 / 5 + 32;
		} else {
			convertedTemperature = (temperatureToConvert - 32) * 5 / 9;
		}

		System.out.printf("%.1f °%c is equals to %.1f °%c\n", temperatureToConvert, choice, convertedTemperature, notChosen);
	}

}
