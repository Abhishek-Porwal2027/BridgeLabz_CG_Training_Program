import java.util.Scanner;
public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();
        System.out.print("Peak Season (Yes/No): ");
        boolean peak = sc.next().equalsIgnoreCase("Yes");
        System.out.print("Weekend (Yes/No): ");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");
        System.out.print("Breakfast (Yes/No): ");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");
        double baseRate = 0;
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }
        double nightlyRate = baseRate;
        if (peak) {
            nightlyRate += baseRate * 0.25;
        }
        if (weekend) {
            nightlyRate += 500;
        }
        if (breakfast) {
            nightlyRate += 350;
        }
        double totalBill = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n",
                          nights, totalBill);
        sc.close();
    }
}
