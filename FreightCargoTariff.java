import java.util.Scanner;
public class FreightCargoTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazard = sc.next();
        String priority = sc.next();
        double rate = 0;
        if (zone == 'N')
            rate = 12;
        else if (zone == 'S')
            rate = 15;
        else if (zone == 'E')
            rate = 18;
        else if (zone == 'W')
            rate = 14;
        double base = weight * rate;
        double heavy = 0;
        double escort = 0;
        if (weight > 50)
            heavy = base * 0.10;
        if (hazard.equals("Yes"))
            escort = 500;
        double total = base + heavy + escort;
        if (priority.equals("Yes"))
            total = total * 1.25;
        System.out.println("Zone Base Charge : Rs " + base);
        System.out.println("Heavy Fee (10%) : Rs " + heavy);
        System.out.println("Hazard Escort Fee : Rs " + escort);
        System.out.println("Priority Total : Rs " + total);
        sc.close();
    }
}
