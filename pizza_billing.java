import java.util.Scanner;

public class pizza_billing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String size;
        int basePrice = 0;
        int pepperoniPrice = 0;
        int extraCheesePrice = 0;
        int finalBill;

        while (true) {
            System.out.print("Enter pizza size (small, medium, large): ");
            size = scanner.nextLine().toLowerCase();
            if (size.equals("small")) {
                basePrice = 100;
                break;
            } else if (size.equals("medium")) {
                basePrice = 200;
                break;
            } else if (size.equals("large")) {
                basePrice = 300;
                break;
            } else {
                System.out.println("Invalid! Try again.");
            }
        }

        System.out.print("Do you want pepperoni? (yes/no): ");
        String pepperoni = scanner.nextLine().toLowerCase();
        if (pepperoni.equals("yes")) {
            if (size.equals("small")) {
                pepperoniPrice = 30;
            } else {
                pepperoniPrice = 50;
            }
        }

        System.out.print("Do you want extra cheese? (yes/no): ");
        String extraCheese = scanner.nextLine().toLowerCase();
        if (extraCheese.equals("yes")) {
            extraCheesePrice = 20;
        }

        finalBill = basePrice + pepperoniPrice + extraCheesePrice;
        System.out.println("Your final bill is: " + finalBill + " rupees");
    }
}
