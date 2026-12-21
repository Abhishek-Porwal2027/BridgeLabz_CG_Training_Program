import java.util.Scanner;
public class ExactChangeCoinNoteMinimumBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Paid Amount: ");
        int paid = sc.nextInt();
        System.out.print("Enter Ticket Fare: ");
        int fare = sc.nextInt();
        int change = paid - fare;
        if (change < 0) {
            System.out.println("Insufficient Payment!");
            sc.close();
            return;
        }
        System.out.println("Change Owed: Rs " + change);
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        for (int denomination : denominations) {
            int count = change / denomination;
            if (count > 0) {
                System.out.print(denomination + "x" + count + " | ");
            }
            change = change % denomination;
        }
        sc.close();
    }
}
