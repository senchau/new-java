import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Vui long input luong cua ban");
        double Salary = scan.nextDouble();
        scan.nextLine();
        System.out.println("Vui long input tinh trang hon nhan cua ban");
        String Status = scan.nextLine();
        double X = 0; // Salary sau thue
        if (Status.equalsIgnoreCase("Married")) {
            X = Salary - 10000000;

        } else if (Status.equalsIgnoreCase("Single")) {
            X = Salary - 5000000;
        } else {
            System.out.println("Invalid Status");
            return;
        }

        // x = 13500000
        double tax = 0;
        if (X <= 5000000) {
            tax = X * (5 / 100);

        } else if (X > 5000000 && X < 10000000) {
            tax = X * (10 / 100);
        } else if (X > 10000000 && X < 18000000) {
            tax = X * (15.0 / 100);
        } else {
            tax = X * (20 / 100);

        }
        System.out.println("Tax cua ban la:" + tax);
    }
}