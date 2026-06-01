import java.util.Scanner;

public class TripPlanning {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);


		System.out.print("Type the average consumption of the car: ");
		double averageConsumption = scanner.nextDouble();
		System.out.print("Type the capacity of the fuel tank: ");
		double fuelTankCapacity = scanner.nextDouble();
		System.out.print("Type the available fuel: ");
		double availableFuel = scanner.nextDouble();
		System.out.print("Type the planned trip distance: ");
		double tripDistance = scanner.nextDouble();

		double maxAutonomy = averageConsumption * fuelTankCapacity;
		double currentAutonomy = averageConsumption * availableFuel; 

		System.out.printf("The maximum autonomy is of %.2f km.\n", maxAutonomy);
		System.out.printf("The currentAutonomy is of %.2f km.\n", currentAutonomy);

		if (currentAutonomy >= tripDistance) System.out.println("You're able to complete the trip without refueling.");
		else System.out.println("You'll need to refuel your car to complete the trip. Be careful!");
	}

}
