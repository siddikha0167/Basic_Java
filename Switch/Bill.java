package Switch;
import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product category: ");
        String category = sc.next().toLowerCase();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        double discount = 0;

        switch (category) {
            case "electronics":
                discount = 10;
                break;

            case "clothing":
                discount = 20;
                break;

            case "grocery":
                discount = 5;
                break;

            case "others":
                discount = 0;
                break;

            default:
                System.out.println("Invalid Category");
                return;
        }

        double finalBill = price - (price * discount / 100);

        System.out.println("Discount = " + discount + "%");
        System.out.println("Final Bill = " + finalBill);
    }
}