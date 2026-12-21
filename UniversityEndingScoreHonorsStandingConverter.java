
import java.util.Scanner;

public class UniversityEndingScoreHonorsStandingConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of 3 subjects: ");

        int mark1 = sc.nextInt();
        int mark2 = sc.nextInt();
        int mark3 = sc.nextInt();

        double percentage = (mark1 + mark2 + mark3) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 &&
                   mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf(
            "Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
            percentage, score, standing
        );

        sc.close();
    }
}
