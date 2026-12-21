
import java.util.Scanner;

public class SmartThermostatSeasonalEnergyModeSelector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        int temp = sc.nextInt();

        String mode;
        String seasonName;

        if (season == 'S' || season == 's') {
            seasonName = "Summer";

            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }

        } else if (season == 'W' || season == 'w') {
            seasonName = "Winter";

            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }

        } else {
            System.out.println("Invalid Season");
            sc.close();
            return;
        }

        System.out.println("Season: " + seasonName +
                " | Temp: " + temp + " C -> Mode: " + mode);

        sc.close();
    }
}
