import java.util.Scanner;
public class TemperatureTracker {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        // variables

        double temperature;
        double totalTemperature = 0;
        double averageTemperature;

        // loop for 5 days

        System.out.println("DAY \t Temperature (C)");

        for (int day = 1 ; day <= 5 ; day ++){
            System.out.print("Day "+ day + ": ");
            temperature = input.nextDouble();

            //get total
            totalTemperature = totalTemperature + temperature;

        }
        // get average temperature

        averageTemperature = totalTemperature / 5; // 5 days

        //display results

        System.out.println("Average Temperature: " + averageTemperature + " C");

        input.close();

    }
}
