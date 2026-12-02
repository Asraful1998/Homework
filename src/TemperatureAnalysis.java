
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TemperatureAnalysis {

    public static void main(String[] args) {

        List<Double> temperatures = new ArrayList<>();

        try {
            File file = new File("temperatures.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextDouble()) {
                temperatures.add(scanner.nextDouble());
            }

            scanner.close();

            if (temperatures.isEmpty()) {
                System.out.println("No temperature data found.");
                return;
            }

            double max = temperatures.get(0);
            double min = temperatures.get(0);
            double sum = 0;

            for (double temperature : temperatures) {

                if (temperature > max) {
                    max = temperature;
                }

                if (temperature < min) {
                    min = temperature;
                }

                sum += temperature;
            }

            double average = sum / temperatures.size();

            System.out.println("Maximum temperature: " + max);
            System.out.println("Minimum temperature: " + min);
            System.out.println("Average temperature: " + average);

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}
