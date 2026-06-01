import java.util.Scanner;

public class AverageCalculator {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		double gradeSum = 0;
		double[] grades = new double[3];

		for (int i = 0; i < 3; i++) {

			System.out.printf("Type the %d° grade: ", i + 1);
			grades[i] = scanner.nextDouble();
			gradeSum += grades[i];
		}

		double average = gradeSum / 3;

		System.out.printf("The average of the provided grades is: %.2f\n", average);

	}
}
